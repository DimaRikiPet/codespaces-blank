# Sleep Tracker App - Приложение для отслеживания сна

Полнофункциональное Android приложение на Kotlin с использованием Jetpack Compose, Material Design 3 и правильной слоистой архитектурой.

## 📋 Требования выполненные:

✅ **Jetpack Compose и Material 3** - Весь UI реализован с использованием Compose и современных Material 3 компонентов

✅ **Минимум 2 экрана**:
- `SleepListScreen` - Список всех периодов сна с возможностью удаления
- `SleepEditScreen` - Форма для добавления/редактирования периода сна

✅ **Navigation Component** - Использован Navigation Compose для навигации между экранами

✅ **Слоистая архитектура (Clean Architecture)**:
```
├── data/ (Слой данных)
│   ├── models/       - Entity модели (Sleep)
│   ├── db/           - Room Database (SleepDatabase, SleepDao, LocalDateTimeConverter)
│   └── repository/   - SleepRepository для доступа к данным
├── domain/ (Бизнес-логика)
│   └── usecase/      - Use Cases (AddSleep, UpdateSleep, DeleteSleep, GetAllSleep, GetSleepById)
└── presentation/ (Слой представления)
    ├── screen/       - Compose экраны
    ├── viewmodel/    - ViewModel и Factory
    ├── navigation/   - Navigation разделение маршрутов
    └── theme/        - Material 3 тема
```

## 🏗️ Архитектура проекта:

### 1. **Data Layer** (com.example.app.data)
- **models/** - Kotlin data classes и Room entities
  - `Sleep.kt` - основная модель с аннотациями Room
  
- **db/** - Слой БД
  - `SleepDatabase.kt` - Room database с Singleton паттерном
  - `SleepDao.kt` - Data Access Object с CRUD операциями
  - `LocalDateTimeConverter.kt` - TypeConverter для LocalDateTime

- **repository/** - Repository pattern
  - `SleepRepository.kt` - Абстракция для доступа к данным

### 2. **Domain Layer** (com.example.app.domain)
- **usecase/** - Бизнес-логика
  - `SleepUseCase.kt` - Use cases для всех операций со сном

### 3. **Presentation Layer** (com.example.app.presentation)
- **screen/** - Compose UI
  - `SleepListScreen.kt` - Экран со списком периодов сна
  - `SleepEditScreen.kt` - Экран редактирования/добавления

- **viewmodel/** - ViewModel
  - `SleepViewModel.kt` - ViewModel с управлением состоянием
  - `SleepViewModelFactory.kt` - Factory для создания ViewModel

- **navigation/** - Маршрутизация
  - `Navigation.kt` - Navigation Compose граф с маршрутами

- **theme/** - Material Design 3
  - `Theme.kt` - Кастомная тема с Material 3 цветами

- **ui/** - Спомогательные компоненты (если нужны)

## 🚀 Установка и запуск:

### На локальной машине:

1. **Установить Android Studio и Android SDK**
   - Скачать с [developer.android.com](https://developer.android.com/studio)

2. **Клонировать проект**
   ```bash
   git clone <project-url>
   cd MyKotlinApp
   ```

3. **Открыть в Android Studio**
   - Файл → Открыть → Выбрать папку проекта

4. **Дождаться синхронизации Gradle**

5. **Запустить приложение**
   - Нажать Run (Shift+F10) или выбрать устройство/эмулятор

## 📦 Зависимости:

### Compose и UI
- `androidx.compose.ui:ui:1.7.0`
- `androidx.compose.material3:material3:1.2.1`
- `androidx.navigation:navigation-compose:2.8.0`

### Persistance (БД)
- `androidx.room:room-runtime:2.6.1`
- `androidx.room:room-ktx:2.6.1`

### Асинхронность
- `org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1`
- `org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1`

### ViewModel
- `androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.1`

## 🎯 Основные возможности:

1. **Просмотр периодов сна** - Список всех записей о сне с информацией о времени и качестве
2. **Добавление нового периода** - Форма с полями для времени начала/конца и оценки качества
3. **Удаление записей** - Возможность удаления периодов из списка
4. **Навигация** - Плавная навигация между экранами

## 🔧 Технические особенности:

- **Clean Architecture** - Четкое разделение слоев
- **MVVM паттерн** - ViewModel для управления состоянием
- **Room Database** - Локальное хранилище данных
- **Flow/StateFlow** - Реактивная передача данных
- **Coroutines** - Асинхронные операции
- **Material Design 3** - Современный дизайн

## 📝 Планы расширения:

- [ ] Добавить аналитику (статистика сна по неделям/месяцам)
- [ ] Экспорт данных в CSV
- [ ] Backup в облако
- [ ] Графики качества сна
- [ ] Уведомления о времени сна
- [ ] Multi-language поддержка

## 📄 Лицензия:

MIT License

---

Создано с использованием современных инструментов разработки для Android ✨
