#!/bin/bash

echo "🚀 Запуск проекта Hakaton Banking..."
echo ""

# Проверяем Docker
if ! command -v docker &> /dev/null; then
    echo "❌ Docker не установлен!"
    echo "📥 Скачай с https://www.docker.com/products/docker-desktop"
    exit 1
fi

echo "✓ Docker найден"
echo ""

# Запускаем контейнеры
echo "🐳 Запускаем Docker контейнеры..."
docker compose up --build -d

echo ""
echo "⏳ Ожидаем инициализации сервисов..."
sleep 5

# Проверяем статус
echo ""
echo "📊 Статус контейнеров:"
docker compose ps

echo ""
echo "✅ Проект запущен!"
echo ""
echo "🌐 Откройте в браузере:"
echo "   Главная: http://localhost"
echo "   Банк:    http://localhost/banking"
echo ""
echo "📋 Команды:"
echo "   docker compose logs -f       # Показать логи"
echo "   docker compose down          # Остановить контейнеры"
echo "   docker compose down -v       # Остановить и удалить данные"
echo ""
