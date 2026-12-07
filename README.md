## Общее описание

Разработайте систему для анализа банковских транзакций клиентов с использованием Java, Stream API и работы с JSON. Система должна предоставлять различные аналитические отчеты на основе транзакций.

## Технические требования

### 1. Иерархия классов

Создайте следующую иерархию классов:

**Базовый класс `Transaction`:**

- `id: String` - уникальный идентификатор транзакции
- `amount: BigDecimal` - сумма транзакции
- `date: LocalDateTime` - дата и время транзакции
- `type: TransactionType` (enum: INCOME, EXPENSE, TRANSFER)
- `description: String` - описание транзакции

**Классы-наследники:**

**`IncomeTransaction` (доход):**

- `incomeSource: IncomeSource` (enum: SALARY, INVESTMENT, FREELANCE, GIFTS, OTHER)
- `payer: String` - источник выплаты

**`ExpenseTransaction` (расход):**

- `expenseCategory: ExpenseCategory` (enum: FOOD, TRANSPORT, UTILITIES, ENTERTAINMENT, HEALTHCARE, SHOPPING, EDUCATION, OTHER)
- `merchant: String` - место совершения расхода

**`TransferTransaction` (перевод):**

- `recipientAccount: String` - счет получателя
- `transferType: TransferType` (enum: INTERNAL, EXTERNAL)

### 2. Работа с JSON

**Структура JSON-файла (`transactions.json`):**

json

{
  "transactions": [
    {
      "type": "INCOME",
      "id": "INC001",
      "amount": 2500.00,
      "date": "2024-01-15T10:30:00",
      "description": "Зарплата за январь",
      "incomeSource": "SALARY",
      "payer": "ООО Рога и копыта"
    },
    {
      "type": "EXPENSE",
      "id": "EXP001", 
      "amount": 150.50,
      "date": "2024-01-16T18:45:00",
      "description": "Продукты в супермаркете",
      "expenseCategory": "FOOD",
      "merchant": "Ашан"
    },
    {
      "type": "TRANSFER",
      "id": "TRF001",
      "amount": 1000.00,
      "date": "2024-01-17T12:00:00",
      "description": "Перевод на накопительный счет",
      "recipientAccount": "ACC789012",
      "transferType": "INTERNAL"
    }
  ]
}

**Требования:**

- Реализовать загрузку транзакций из JSON-файла
- Поддержать полиморфную десериализацию (правильное создание объектов нужного типа на основе поля "type")
- Реализовать экспорт отчетов в JSON-формат

### 3. Аналитические методы (реализовать с использованием Stream API)

Реализуйте следующие методы:

#### 3.1. Базовая аналитика

- **`getTotalBalance()`** - расчет общего баланса (сумма доходов - сумма расходов)
- **`getTransactionCountByType()`** - количество транзакций по типам
- **`getLargestTransaction()`** - поиск самой крупной транзакции

#### 3.2. Анализ доходов

- **`getTotalIncomeBySource()`** - сумма доходов по источникам
- **`getTopIncomeSources(int limit)`** - топ-N источников дохода по сумме
- **`getMonthlyIncomeTrend()`** - динамика доходов по месяцам

#### 3.3. Анализ расходов

- **`getTotalExpenseByCategory()`** - сумма расходов по категориям
- **`getTopExpenseCategories(int limit)`** - топ-N категорий расходов
- **`getAverageExpenseByCategory()`** - средний расход по категориям

#### 3.4. Анализ переводов

- **`getTransferStatistics()`** - статистика по переводам (внутренние/внешние)
- **`getLargestTransfers(int count)`** - список самых крупных переводов

#### 3.5. Временной анализ

- **`getDailySpending(LocalDate date)`** - расходы за конкретный день
- **`getWeeklySummary(LocalDate startDate)`** - сводка за неделю
- **`getTransactionsInDateRange(LocalDateTime start, LocalDateTime end)`** - транзакции в диапазоне дат

#### 3.6. Безопасность и мониторинг

- **`findSuspiciousTransactions()`** - поиск подозрительных операций:
    
    - транзакции > 100,000 руб.
    - множественные транзакции в короткий период времени
    - необычно крупные для категории расходы

- **`getHighFrequencyTransactions(int threshold)`** - транзакции с высокой частотой

### 4. Отчетность

Реализуйте генерацию отчетов в JSON:

- **`generateFinancialSummaryReport()`** - общий финансовый отчет
- **`generateCategoryAnalysisReport()`** - детальный анализ по категориям
- **`generateSecurityReport()`** - отчет о подозрительных операциях

## Требования к реализации

1. **Stream API:** Все аналитические методы должны использовать Stream API
2. **Коллекции:** Использовать appropriate коллекции для хранения транзакций
3. **Обработка ошибок:** Валидация данных, обработка исключительных ситуаций
4. **Чистота кода:** Следование принципам ООП, разделение ответственности
5. **Тестирование:** (Опционально) Написать базовые тесты для ключевых методов

## Ожидаемый результат

Программа должна:

- Загружать транзакции из JSON-файла
- Предоставлять консольный интерфейс для выбора аналитических отчетов
- Выводить результаты анализа в читаемом формате
- Экспортировать отчеты в JSON-файлы
- Обрабатывать различные сценарии (пустые данные, ошибки формата и т.д.)
