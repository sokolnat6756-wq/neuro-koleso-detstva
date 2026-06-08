# 🌈 НейроКолесо Детства

**Слоган:** «Каждый день — новое приключение!»

[![Release](https://img.shields.io/github/v/release/sokolnat6756-wq/neuro-koleso-detstva?label=Release&color=7B61FF)](https://github.com/sokolnat6756-wq/neuro-koleso-detstva/releases/latest)
[![Android](https://img.shields.io/badge/Android-7.0%2B-green?logo=android&logoColor=white)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Детское Android-приложение для детей **4–10 лет**. Ребёнок крутит яркое колесо и получает случайное задание — творческое, подвижное, смешное или доброе.

<p align="center">
  <a href="https://github.com/sokolnat6756-wq/neuro-koleso-detstva/releases/latest/download/neuro-koleso-detstva-v1.0.apk">
    <img src="https://img.shields.io/badge/⬇️_Скачать_APK-v1.0-7B61FF?style=for-the-badge" alt="Скачать APK">
  </a>
</p>

---

## 📱 Скриншоты

| Главный экран | Карточка задания | Достижения |
|:---:|:---:|:---:|
| ![Главный экран](docs/screenshots/01-main-screen.png) | ![Карточка задания](docs/screenshots/02-task-card.png) | ![Достижения](docs/screenshots/03-achievements.png) |

---

## 💡 О проекте

«НейроКолесо Детства» — офлайн-игра-рулетка с полезными заданиями. Без интернета, регистрации и подписок. Каждый запуск — маленькое приключение: нарисовать, попрыгать, обнять маму, разгадать загадку или выполнить робот-миссию.

Приложение развивает воображение, моторику и эмоциональный интеллект через игровую механику «колеса фортуны».

---

## ✨ Функции приложения

- **Колесо с 8 категориями** — красочное вращающееся колесо с эмодзи-категориями
- **100 случайных заданий** — разнообразные активности для дома и семьи
- **Плавные анимации** — ускорение, замедление, подсветка сектора, эффект остановки
- **Конфетти** — праздничный эффект после выполнения задания
- **Карточка задания** — анимированное появление с описанием
- **Экран достижений** — статистика: выполненные задания, запуски колеса, любимая категория
- **Локальное сохранение** — данные хранятся на устройстве (SharedPreferences)
- **Экран «О приложении»** — информация об авторе и проекте
- **Адаптивный дизайн** — поддержка телефонов и планшетов

---

## 🎯 Категории заданий

| Категория | Эмодзи | Заданий |
|-----------|--------|---------|
| Творчество | 🎨 | 13 |
| Движение | 🤸 | 13 |
| Загадки | 🧠 | 13 |
| Веселье | 😂 | 13 |
| Добрые дела | ❤️ | 12 |
| Развитие | 📚 | 12 |
| Робот-миссии | 🤖 | 12 |
| Сюрпризы | 🌈 | 12 |

**Итого: 100 заданий**

---

## 🛠 Технологии

| Технология | Назначение |
|------------|------------|
| **Kotlin** | Основной язык разработки |
| **Android SDK 36** | Платформа Android |
| **Gradle 8.2** | Система сборки |
| **Material Design 3** | UI-компоненты и стиль |
| **View Binding** | Безопасная работа с макетами |
| **Custom Views (Canvas)** | Колесо и конфетти |
| **ValueAnimator** | Анимации вращения и эффектов |
| **SharedPreferences** | Локальное хранение статистики |
| **ConstraintLayout** | Адаптивная вёрстка |

---

## ⬇️ Скачать APK

Готовое приложение доступно в [GitHub Releases](https://github.com/sokolnat6756-wq/neuro-koleso-detstva/releases/latest):

**[Скачать neuro-koleso-detstva-v1.0.apk](https://github.com/sokolnat6756-wq/neuro-koleso-detstva/releases/latest/download/neuro-koleso-detstva-v1.0.apk)**

> Для установки на Android включите «Установку из неизвестных источников» для браузера или файлового менеджера.

---

## 🚀 Сборка из исходников

### Требования

- [Android Studio](https://developer.android.com/studio) (Hedgehog или новее)
- JDK 17+ (входит в Android Studio)
- Android SDK (API 24–36)

### Запуск

1. Откройте папку проекта в Android Studio
2. Дождитесь синхронизации Gradle
3. Нажмите **Run ▶** или выполните:

```bash
gradlew.bat assembleDebug
```

### Release APK

```bash
gradlew.bat assembleRelease
```

Файл: `app/build/outputs/apk/release/app-release-unsigned.apk`

---

## 📁 Структура проекта

```
NeuroKolesoDetstva/
├── app/src/main/
│   ├── java/com/neurokoleso/detstva/
│   │   ├── MainActivity.kt           — главный экран
│   │   ├── AchievementsActivity.kt   — достижения
│   │   ├── AboutActivity.kt          — о приложении
│   │   ├── WheelView.kt              — кастомное колесо
│   │   ├── ConfettiView.kt           — эффект конфетти
│   │   ├── TasksData.kt              — 100 заданий
│   │   ├── TaskRepository.kt         — логика заданий
│   │   └── StatsRepository.kt        — статистика
│   └── res/                          — макеты, drawable, строки
├── docs/screenshots/                   — скриншоты для README
├── build.gradle.kts
└── gradlew.bat
```

---

## 👤 Автор

**Наталья Камалова**

*Создано с помощью искусственного интеллекта*

---

## 📄 Лицензия

Проект распространяется под лицензией [MIT](LICENSE).

**Версия приложения:** 3.7 | **minSdk:** 24 (Android 7.0) | **targetSdk:** 33
