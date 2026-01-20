package ru.bogomolov.familybudget.dao.enums

/**
 * Направление счёта.
 */
enum class AccountDirection {
  /**
   * Доходный.
   */
  DEBIT,

  /**
   * Расходный.
   */
  CREDIT,
}

/**
 * Статус счёта.
 */
enum class AccountState {
  /**
   * Создан, но неактивный.
   */
  CREATED,

  /**
   * Активный, допустимо проведение операций.
   */
  ACTIVE,

  /**
   * Заблокирован, проведение операций невозможно, возможен перевод в статус ACTIVE или CLOSED.
   */
  LOCKED,

  /**
   * Закрыт, конечный статус, переводы и операции по счёту невозможны.
   */
  CLOSED,
}

/**
 * Статус операции.
 */
enum class AccountTransactionState {
  /**
   * Транзакция создана.
   */
  CREATED,

  /**
   * Транзакция находится в обработке.
   */
  PENDING,

  /**
   * Ошибка в ходе процессинга.
   */
  INTERNAL_PROCESSING_ERROR,

  /**
   * Таймаут.
   */
  TIMEOUT,

  /**
   * Ошибка вызова удалённого сервиса.
   */
  EXTERNAL_SERVICE_CALL_ERROR,

  /**
   * Успешно завершена.
   */
  COMPLETED,

  /**
   * Отмена на стороне процессинга.
   */
  REJECTED,

  /**
   * Отмена по причине мотивированного отказа на стороне внешнего сервиса.
   */
  REJECTED_BY_EXTERNAL_SERVICE,
}