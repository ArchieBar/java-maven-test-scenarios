# FProject

Небольшой Maven-проект на Java 21, который демонстрирует три разных сценария
автотестов для одного базового класса:

- ✅ успешные тесты
- ⏭️ пропущенные тесты
- ❌ намеренно падающие тесты

## ✨ Что это за проект

В проекте есть базовый класс `ResultAnalyzer`, у которого реализованы простые методы:

- получение имени анализатора
- сложение двух чисел
- проверка, считается ли результат успешным

Проект нужен не для сложной бизнес-логики, а для демонстрации того, как Maven и JUnit
ведут себя при разных исходах тестов.

## 🧱 Структура проекта

- `src/main/java/failure/project/ResultAnalyzer.java` — базовый класс
- `src/main/java/failure/project/Main.java` — минимальный пример запуска
- `src/test/java/failure/project/ResultAnalyzerSuccessTest.java` — успешные тесты
- `src/test/java/failure/project/ResultAnalyzerSkippedTest.java` — пропущенные тесты
- `src/test/java/failure/project/ResultAnalyzerFailureTest.java` — падающие тесты

## 🧪 Сценарии тестирования

### ✅ Success Scenario

Класс: `ResultAnalyzerSuccessTest`

Тесты в этом сценарии должны проходить успешно:

- `shouldStoreAnalyzerName`
- `shouldReturnCorrectSum`
- `shouldRecognizeSuccessfulScore`
- `shouldRejectUnsuccessfulScore`

Ожидаемый результат:


| Тип результата | Количество |
|---|-----------:|
| ✅ Passed |          4 |
| ⏭️ Skipped |          0 |
| ❌ Failed |          0 |

### ⏭️ Skipped Scenario

Класс: `ResultAnalyzerSkippedTest`

Тесты в этом сценарии пропускаются намеренно через `Assume.assumeTrue(false)`:

- `shouldBeSkippedIntentionally`
- `shouldSkipNameValidationIntentionally`
- `shouldSkipScoreValidationIntentionally`

Ожидаемый результат:


| Тип результата | Количество |
|---|-----------:|
| ✅ Passed |          0 |
| ⏭️ Skipped |          3 |
| ❌ Failed |          0 |

### ❌ Failure Scenario

Класс: `ResultAnalyzerFailureTest`

Тесты в этом сценарии падают намеренно из-за неверных ожиданий:

- `shouldFailIntentionally`
- `shouldFailOnWrongAnalyzerName`
- `shouldFailOnWrongScoreExpectation`

Ожидаемый результат:


| Тип результата | Количество |
|---|-----------:|
| ✅ Passed |          0 |
| ⏭️ Skipped |          0 |
| ❌ Failed |          3 |

## 📊 Общий ожидаемый итог

Если запустить все тесты вместе, получится такой итог:

| Тип результата | Количество |
|---|---:|
| ✅ Passed | 4 |
| ⏭️ Skipped | 3 |
| ❌ Failed | 3 |

Важно: итоговая сборка Maven должна завершиться с ошибкой, потому что в проекте есть
намеренно падающие тесты.

## ▶️ Запуск

```bash
mvn test
```

Ожидаемое поведение:

```text
Build status: FAILED
Reason: the project contains intentionally failing tests
```

## 📝 Документация в коде

Весь код задокументирован через Javadoc:

- у классов есть описание назначения
- у методов есть описание поведения, параметров и результата
- у тестов есть краткое объяснение их роли в проекте

## ⚠️ Примечание

Чтобы команда `mvn test` запускалась из консоли, Maven должен быть установлен и
доступен через `PATH`.
