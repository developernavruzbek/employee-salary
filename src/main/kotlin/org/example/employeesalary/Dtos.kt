package org.example.employeesalary

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.time.LocalDate
import java.util.Date


data class BaseMessage(
    val code: Long? = null,
    val message: String? = null
)

data class RegionRequest(
    @field:NotBlank
   val name: String
)

data class RegionUpdate(
    @field:Size(max = 50, message = "Regin name 50 ta belgidan oshmasligi kerak")
    val name:String?
)

data class RegionResponse(
    val id: Long,
    val name: String,
    val createdDate: Date?,
    val modifiedDate: Date?
)
data class OrganizationRequest(
    val name: String,
    val regionId: Long,
    val parentId: Long? = null
)

data class OrganizationUpdate(
    val name: String?,
    val regionId: Long?,
    val parentId: Long?
)

data class OrganizationResponse(
    val id: Long,
    val name: String,
    val region: RegionResponse,
    val parentId: Long?,
    val createdDate: Date?,
    val modifiedDate: Date?
)

data class EmployeeRequest(
    val firstName: String,
    val lastName: String,
    val pinfl: String,
    val hireDate: LocalDate,
    val organizationId: Long
)

data class EmployeeUpdate(
    val firstName: String?,
    val lastName: String?,
    val pinfl: String?,
    val hireDate: LocalDate?,
    val organizationId: Long?
)

data class EmployeeResponse(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val pinfl: String,
    val hireDate: LocalDate,
    val organization: OrganizationResponse,
    val createdDate: Date?,
    val modifiedDate: Date?
)
data class CalculationRequest(
    val employeeId: Long,
    val organizationId: Long,
    val amount: Double,
    val rate: Double,
    val date: LocalDate,
    val calculationType: CalculationType
)

data class CalculationUpdate(
    val amount: Double?,
    val rate: Double?,
    val date: LocalDate?,
    val organizationId: Long?,
    val calculationType: CalculationType?
)

data class CalculationResponse(
    val id: Long,
    val employee: EmployeeResponse,
    val organization: OrganizationResponse,
    val amount: Double,
    val rate: Double,
    val date: LocalDate,
    val calculationType: CalculationType,
    val createdDate: Date?,
    val modifiedDate: Date?
)

data class MonthlyStatsResponse(
    val year: Int,
    val month: Int,
    val totalAmount: Double,
    val totalRate: Double,
    val employeeCount: Long
)
data class HighRateEmployeeStatsResponse(
    val pinfl: String,
    val fullName: String,
    val totalRate: Double,
    val totalAmount: Double
)

data class MultiRegionEmployeeStatsResponse(
    val pinfl: String,
    val fullName: String,
    val totalOrganizations: Long,
    val totalSalary: Double
)
data class OrganizationMonthlyStatsResponse(
    val employee: EmployeeResponse,
    val organization: OrganizationResponse,
    val averageSalary: Double
)
data class EmployeeVacationStatsResponse(
    val employee: EmployeeResponse,
    val organization: OrganizationResponse,
    val salaryAmount: Double,
    val vacationAmount: Double
)




