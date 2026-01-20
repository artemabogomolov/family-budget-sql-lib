package ru.bogomolov.familybudget.dao.mappers.domain

import org.apache.ibatis.annotations.Mapper
import ru.bogomolov.familybudget.dao.mappers.base.AbstractBusinessMapper
import ru.bogomolov.familybudget.dao.model.CurrencyDictionaryItem
import ru.bogomolov.familybudget.dao.model.OKOFDictionaryItem
import ru.bogomolov.familybudget.dao.model.OKSMDictionaryItem

/**
 * Маппер для работы с общероссийским классификатором валют.
 */
@Mapper
interface CurrencyDictionaryItemMapper : AbstractBusinessMapper<CurrencyDictionaryItem>

/**
 * Маппер для работы с общероссийским классификатором основных фондов.
 */
@Mapper
interface OKOFDictionaryItemMapper : AbstractBusinessMapper<OKOFDictionaryItem>

/**
 * Маппер для работы с общероссийским классификатором стран мира.
 */
@Mapper
interface OKSMDictionaryItemMapper : AbstractBusinessMapper<OKSMDictionaryItem>