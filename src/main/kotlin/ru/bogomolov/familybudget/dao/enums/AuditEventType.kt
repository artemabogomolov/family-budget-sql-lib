package ru.bogomolov.familybudget.dao.enums

/**
 * Тип события аудита.
 */
enum class AuditEventType {
  /**
   * Пользователь создан.
   */
  USER_CREATED,

  /**
   * Информация по пользователю изменена.
   */
  USER_INFO_MODIFIED,

  /**
   * Информация по пользователю просмотрена.
   */
  USER_INFO_VIEWED,

  /**
   * Выдано разрешение на создание объекта "Семья".
   */
  USER_GRANT_AUTHORITY_FAMILY_CREATED,

  /**
   * Пользователь заблокирован.
   */
  USER_LOCKED,

  /**
   * Пользователь удалён.
   */
  USER_DELETED,

  /**
   * Пользователь произвёл вход.
   */
  USER_LOGGED_IN,

  /**
   * Пользователь произвёл выход.
   */
  USER_LOGGED_OUT,

  /**
   * Пользователь сменил пароль.
   */
  USER_CHANGED_PASSWORD,

  /**
   * Пользователь создал объект "Семья".
   */
  USER_CREATED_FAMILY,

  /**
   * Пользователь создал объект "Член семьи".
   */
  USER_CREATED_FAMILY_MEMBER,
}