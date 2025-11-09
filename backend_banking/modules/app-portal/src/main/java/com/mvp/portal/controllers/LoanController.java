package com.mvp.portal.controllers;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
// было: import com.mvp.portal.clients.LoansClient;
import com.mvp.ob.ObLoansClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/loans")
public class LoanController {

    private static final Logger logger = LoggerFactory.getLogger(LoanController.class);

    private final ObLoansClient loansClient; // было: LoansClient
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${api.base-url}")
    private String apiBaseUrl;

    @Autowired
    public LoanController(ObLoansClient loansClient, // было: LoansClient
                          RestTemplate restTemplate,
                          ObjectMapper objectMapper) {
        this.loansClient = loansClient;
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public String showLoanPage(Model model) {
        try {
            JsonNode products = loansClient.getAvailableLoanProducts();
            model.addAttribute("products", products);
            return "loan";
        } catch (Exception e) {
            logger.error("Ошибка при загрузке продуктов: {}", e.getMessage());
            model.addAttribute("error", "Не удалось загрузить продукты");
            return "loan";
        }
    }

    @PostMapping("/apply")
    public String applyForLoan(
            @RequestParam("productCode") String productCode,
            @RequestParam(value = "amount", required = false) String amount,
            Model model) {

        try {
            logger.info("Отправка заявки на кредит для продукта: {}", productCode);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("productCode", productCode);
            requestBody.put("amount", amount != null ? amount : "10000");

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

            String url = apiBaseUrl + "/loans";
            logger.info("POST {}", url);

            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    request,
                    String.class
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                logger.info("Заявка успешно создана: {}", response.getBody());
                model.addAttribute("success", "Кредит успешно оформлен!");
                return "redirect:/";
            } else {
                logger.error("Ошибка при создании кредита: {}", response.getStatusCode());
                model.addAttribute("error", "Не удалось создать заявку. Код ответа: " + response.getStatusCode());
                return "loan";
            }

        } catch (HttpClientErrorException e) {
            logger.error("Ошибка HTTP при создании кредита: {}", e.getResponseBodyAsString());
            model.addAttribute("error", "Ошибка при создании кредита: " + e.getStatusCode());
            return "loan";
        } catch (Exception e) {
            logger.error("Не удалось создать заявку на кредит", e);
            model.addAttribute("error", "Не удалось создать заявку: " + e.getMessage());
            return "loan";
        }
    }
}
