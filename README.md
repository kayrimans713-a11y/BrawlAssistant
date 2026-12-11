# Brawl Assistant — Android starter project

Минималистичный стартовый проект на Kotlin + Jetpack Compose для Realme C67 / Android 14–15.

## Что уже есть
- Главный экран и нижняя навигация.
- Раздел «Анализ» с демонстрационным переключателем.
- Раздел «Тренер» с тактическими подсказками.
- Раздел статистики и настроек.
- Никаких скрытых действий в Brawl Stars и автоматического ввода касаний.

## Сборка APK через Android Studio
1. Установите Android Studio и Android SDK 35.
2. Распакуйте архив и откройте папку `BrawlAssistant` через **Open**.
3. Дождитесь Gradle Sync.
4. Выберите **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. APK появится в `app/build/outputs/apk/debug/app-debug.apk`.

Требования: JDK 17, Android SDK 35, Gradle 8.9 (Android Studio обычно настроит сборку автоматически).

## Сборка APK через GitHub Actions
В проект добавлен workflow `.github/workflows/android-apk.yml`.
1. Создайте пустой GitHub-репозиторий и загрузите туда содержимое этой папки.
2. Откройте вкладку **Actions** и запустите **Build Android APK** через **Run workflow** (или дождитесь сборки после push в `main`).
3. Откройте завершённый запуск workflow и скачайте artifact `Brawl-Assistant-debug`.
4. Внутри архива будет `app-debug.apk`.

## Следующий этап
Можно добавить добровольный захват экрана через Android MediaProjection и распознавание объектов для выдачи подсказок. Автоматическое управление реальными онлайн-матчами и обход античита в проект не входят. Автономный бот может быть реализован в отдельном тренировочном симуляторе.
