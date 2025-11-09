# Hakaton Banking Project

Полный проект с фронтенд сайтом и банковским бэкенд приложением, запускаемые через Docker Compose.

## Структура проекта

```
complete_project/
├── frontend_hakaton/          # Главный сайт (HTML/CSS/JS)
├── backend_banking/           # Банковский backend (Java/Spring Boot)
├── docker-compose.yml         # Конфиг Docker Compose
├── Dockerfile.nginx           # Dockerfile для nginx (фронтенд)
├── nginx.conf                 # Конфиг nginx
├── .gitignore
└── README.md
```

## Требования

- Docker Desktop
- VS Code (опционально)
- Git (опционально)

## Запуск проекта

### 1. Клонируем или распаковываем проект

```bash
cd complete_project
```

### 2. Запускаем через Docker Compose

```bash
docker compose up --build -d
```

Или если используешь Docker Desktop через VS Code:
1. Открой папку в VS Code
2. Нажми на иконку Docker в левой панели
3. Кликни "Compose Up" или выполни команду выше

### 3. Открываем в браузере

- **Главная страница**: http://localhost
- **После нажатия "Вход"**: http://localhost/banking

## Как это работает

1. **Frontend (nginx)**
   - Порт: 80
   - `/` → главный сайт hakaton
   - `/banking` → страница входа в банк
   - Все статические файлы: CSS, JS, изображения

2. **Backend (Java/Spring)**
   - Порт: 8080
   - API endpoints: `/api/*`
   - База данных: MySQL в контейнере

3. **Database (MySQL)**
   - Порт: 3306
   - Имя БД: banking
   - Пользователь: banking_user

## Структура URL

- `http://localhost` - главная (hakaton)
- `http://localhost/banking` - страница входа (banking portal)
- `http://localhost:8080/api/*` - API endpoints

## Обновление кода

После изменений в коде:

```bash
# Пересобираем контейнеры
docker compose up --build -d

# Или только фронтенд
docker compose up --build -d frontend
```

## Остановка контейнеров

```bash
docker compose down

# С удалением volumes (базы данных)
docker compose down -v
```

## Логи

```bash
# Все сервисы
docker compose logs -f

# Только фронтенд
docker compose logs -f frontend

# Только backend
docker compose logs -f banking-backend

# Только БД
docker compose logs -f banking-db
```

## Переменные окружения

Отредактируй в `docker-compose.yml`:

```yaml
environment:
  - DATABASE_URL=jdbc:mysql://banking-db:3306/banking
  - DATABASE_USER=banking_user
  - DATABASE_PASSWORD=banking_pass
```

## Проблемы и решения

### Порт 80 занят
```bash
# Linux/Mac: используй порт 8000
# В docker-compose.yml измени: "8000:80"
```

### Контейнер не стартует
```bash
# Проверь логи
docker compose logs

# Пересобрать
docker compose down
docker compose up --build -d
```

### Фронтенд не видит backend
Убедись что оба контейнера в одной сети (`hakaton-network`)

```bash
docker network ls
docker network inspect hakaton-network
```

## Разработка

### Работа с фронтенд кодом
Все файлы в `/frontend_hakaton` - просто отредактируй и пересобери контейнер.

### Работа с backend кодом
Backend находится в `/backend_banking` - это Maven проект, пересобирается при `docker compose up --build`.

## Дополнительно

- Nginx конфиг: `nginx.conf`
- Docker Compose: `docker-compose.yml`
- Hakaton frontend: `frontend_hakaton/index.html`
- Banking backend: `backend_banking/pom.xml`

PTUenjoyers team, 2025.
Даниил Бычков
Андрей Денисов
Ярослав Поляков
