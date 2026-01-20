package ru.bogomolov.familybudget.dao.mappers.domain

import org.apache.ibatis.annotations.Mapper
import ru.bogomolov.familybudget.dao.mappers.base.AbstractBusinessMapper
import ru.bogomolov.familybudget.dao.model.BirthCertificate
import ru.bogomolov.familybudget.dao.model.DeathCertificate
import ru.bogomolov.familybudget.dao.model.Family
import ru.bogomolov.familybudget.dao.model.FamilyMember
import ru.bogomolov.familybudget.dao.model.HouseHold
import ru.bogomolov.familybudget.dao.model.IdentifiedPersonDocument
import ru.bogomolov.familybudget.dao.model.People
import ru.bogomolov.familybudget.dao.model.Pet

/**
 *
 */
@Mapper
interface HouseHoldMapper : AbstractBusinessMapper<HouseHold>

/**
 *
 */
@Mapper
interface FamilyMapper : AbstractBusinessMapper<Family>

/**
 *
 */
@Mapper
interface FamilyMemberMapper : AbstractBusinessMapper<FamilyMember>

/**
 *
 */
@Mapper
interface BirthCertificateMapper : AbstractBusinessMapper<BirthCertificate>

/**
 *
 */
@Mapper
interface IdentifiedPersonDocumentMapper : AbstractBusinessMapper<IdentifiedPersonDocument>

/**
 *
 */
@Mapper
interface DeathCertificateMapper : AbstractBusinessMapper<DeathCertificate>

/**
 *
 */
@Mapper
interface PeopleMapper : AbstractBusinessMapper<People>

/**
 *
 */
@Mapper
interface PetMapper : AbstractBusinessMapper<Pet>