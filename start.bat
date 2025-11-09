@echo off
setlocal enabledelayedexpansion

echo 🚀 Запуск проекта Hakaton Banking...
echo.

REM Проверяем Docker
docker --version >nul 2>&1
if errorlevel 1 (
    echo ❌ Docker не установлен!
    echo 📥 Скачай с https://www.docker.com/products/docker-desktop
    pause
    exit /b 1
)

echo ✓ Docker найден
echo.

REM Запускаем контейнеры
echo 🐳 Запускаем Docker контейнеры...
docker compose up --build -d

echo.
echo ⏳ Ожидаем инициализации сервисов (5 секунд)...
timeout /t 5 /nobreak

REM Проверяем статус
echo.
echo 📊 Статус контейнеров:
docker compose ps

echo.
echo ✅ Проект запущен!
echo.
echo 🌐 Откройте в браузере:
echo    Главная: http://localhost
echo    Банк:    http://localhost/banking
echo.
echo 📋 Команды:
echo    docker compose logs -f       - Показать логи
echo    docker compose down          - Остановить контейнеры
echo    docker compose down -v       - Остановить и удалить данные
echo.
pause
