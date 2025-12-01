package org.example.employeesalary

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MappedSuperclass
import jakarta.persistence.Table
import jakarta.persistence.Temporal
import jakarta.persistence.TemporalType
import org.hibernate.annotations.ColumnDefault
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDate
import java.util.Date

@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
open class BaseEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,
    @CreatedDate @Temporal(TemporalType.TIMESTAMP) var createdDate: Date? = null,
    @LastModifiedDate @Temporal(TemporalType.TIMESTAMP) var modifiedDate: Date? = null,
    @CreatedBy var createdBy: String? = null,
    @LastModifiedBy var lastModifiedBy: String? = null,
    @Column(nullable = false) @ColumnDefault(value = "false") var deleted: Boolean = false,
)

@Entity
@Table(name = "regions")
class Region(

    @Column(nullable = false, unique = true, length = 100)
    var name: String,

    ) : BaseEntity()

@Entity
@Table(name = "organizations")
class Organization(

    @Column(nullable = false, length = 200)
    var name: String,

    @ManyToOne(optional = false)
    @JoinColumn(name = "region_id", nullable = false)
    var region: Region,

    @ManyToOne
    @JoinColumn(name = "parent_id")
    var parent: Organization? = null

) : BaseEntity()

@Entity
@Table(name = "employees")
class Employee(

    @Column(nullable = false, length = 100)
    var firstName: String,

    @Column(nullable = false, length = 100)
    var lastName: String,

    @Column(nullable = false, unique = true, length = 14)
    var pinfl: String,

    @Column(nullable = false)
    var hireDate: LocalDate,

    @ManyToOne(optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    var organization: Organization

) : BaseEntity()

@Entity
@Table(name = "calculation_table")
class CalculationTable(

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    var employee: Employee,

    @Column(nullable = false)
    var amount: Double,

    @Column(nullable = false)
    var rate: Double,

    @Column(nullable = false)
    var date: LocalDate,

    @ManyToOne(optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    var organization: Organization,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    var calculationType: CalculationType

) : BaseEntity()


