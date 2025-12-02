package org.example.employeesalary

import jakarta.persistence.EntityManager
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.domain.Specification
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Query
import org.springframework.data.jpa.repository.support.JpaEntityInformation
import org.springframework.data.jpa.repository.support.SimpleJpaRepository
import org.springframework.data.repository.NoRepositoryBean
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@NoRepositoryBean
interface BaseRepository<T : BaseEntity> : JpaRepository<T, Long>, JpaSpecificationExecutor<T> {
    fun findByIdAndDeletedFalse(id: Long): T?
    fun trash(id: Long): T?
    fun trashList(ids: List<Long>): List<T?>
    fun findAllNotDeleted(): List<T>
    fun findAllNotDeleted(pageable: Pageable): Page<T>
}


class BaseRepositoryImpl<T : BaseEntity>(
    entityInformation: JpaEntityInformation<T, Long>, entityManager: EntityManager
) : SimpleJpaRepository<T, Long>(entityInformation, entityManager), BaseRepository<T> {

    val isNotDeletedSpecification = Specification<T> { root, _, cb -> cb.equal(root.get<Boolean>("deleted"), false) }

    override fun findByIdAndDeletedFalse(id: Long) = findByIdOrNull(id)?.run { if (deleted) null else this }

    @Transactional
    override fun trash(id: Long): T? = findByIdOrNull(id)?.run {
        deleted = true
        save(this)
    }

    override fun findAllNotDeleted(): List<T> = findAll(isNotDeletedSpecification)
    override fun findAllNotDeleted(pageable: Pageable): Page<T> = findAll(isNotDeletedSpecification, pageable)
    override fun trashList(ids: List<Long>): List<T?> = ids.map { trash(it) }
}

@Repository
interface RegionRepository : BaseRepository<Region>{
    fun existsByName(name: String): Boolean
}

@Repository
interface OrganizationRepository : BaseRepository<Organization> {
    fun existsByNameAndRegionId(name: String, regionId: Long): Boolean

    @Query("""
    SELECT o.id 
    FROM Organization o 
    WHERE o.id = :orgId OR o.parent.id = :orgId
""")
    fun getAllOrgIds(orgId: Long): List<Long>
}

@Repository
interface EmployeeRepository : BaseRepository<Employee> {
    fun existsByPinfl(pinfl: String): Boolean
}


@Repository
interface CalculationRepository : BaseRepository<CalculationTable> {


    @Query("""
SELECT 
  e.pinfl,
  CONCAT(e.firstName, ' ', e.lastName),
  SUM(c.rate),
  SUM(c.amount)
FROM CalculationTable c
JOIN c.employee e
WHERE 
  EXTRACT(YEAR FROM c.date) = :year AND
  EXTRACT(MONTH FROM c.date) = :month AND
  c.deleted = false
GROUP BY e.pinfl, e.firstName, e.lastName
HAVING SUM(c.rate) > :minRate
""")
    fun getHighRateEmployees(year: Int, month: Int, minRate: Double): List<Array<Any>>



    @Query("""
SELECT 
    e.pinfl,
    CONCAT(e.firstName, ' ', e.lastName) AS fullName,
    COUNT(DISTINCT o.id) AS totalOrganizations,
    SUM(c.amount) AS totalSalary
FROM CalculationTable c
JOIN c.employee e
JOIN c.organization o
WHERE 
    EXTRACT(YEAR FROM c.date) = :year AND
    EXTRACT(MONTH FROM c.date) = :month AND
    c.deleted = false
GROUP BY 
    e.pinfl, e.firstName, e.lastName
HAVING 
    COUNT(DISTINCT o.region.id) > 1
""")
    fun getMultiRegionEmployees(year: Int, month: Int): List<Array<Any>>


    @Query("""
SELECT c.employee, c.organization, AVG(c.amount)
FROM CalculationTable c
WHERE 
  c.organization.id IN :orgIds AND
  EXTRACT(YEAR FROM c.date) = :year AND
  EXTRACT(MONTH FROM c.date) = :month AND
  c.deleted = false AND
  c.calculationType = org.example.employeesalary.CalculationType.SALARY
GROUP BY c.employee, c.organization
""")
    fun getOrganizationMonthlyStatsByOrgIds(orgIds: List<Long>, year: Int, month: Int): List<Array<Any>>



    @Query("""
SELECT 
  c.employee,
  c.organization,
  SUM(CASE WHEN c.calculationType = org.example.employeesalary.CalculationType.SALARY THEN c.amount ELSE 0 END),
  SUM(CASE WHEN c.calculationType = org.example.employeesalary.CalculationType.VACATION THEN c.amount ELSE 0 END)
FROM CalculationTable c
WHERE 
  EXTRACT(YEAR FROM c.date) = :year AND
  EXTRACT(MONTH FROM c.date) = :month AND
  c.deleted = false AND
  c.calculationType IN (org.example.employeesalary.CalculationType.SALARY, org.example.employeesalary.CalculationType.VACATION)
GROUP BY c.employee, c.organization
HAVING SUM(CASE WHEN c.calculationType = org.example.employeesalary.CalculationType.VACATION THEN c.amount ELSE 0 END) > 0
""")
    fun getEmployeesWithVacation(year: Int, month: Int): List<Array<Any>>

}

