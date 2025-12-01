package org.example.employeesalary

import org.springframework.stereotype.Component

@Component
class RegionMapper {

    fun toEntity(req: RegionRequest): Region {
        return Region(
            name = req.name
        )
    }

    fun toResponse(entity: Region): RegionResponse {
        return RegionResponse(
            id = entity.id!!,
            name = entity.name,
            createdDate = entity.createdDate,
            modifiedDate = entity.modifiedDate
        )
    }

}
@Component
class OrganizationMapper(
    private val regionMapper: RegionMapper
) {
    fun toEntity(req: OrganizationRequest, region: Region, parent: Organization? = null) =
        Organization(
            name = req.name,
            region = region,
            parent = parent
        )

    fun toResponse(entity: Organization): OrganizationResponse =
        OrganizationResponse(
            id = entity.id!!,
            name = entity.name,
            region = regionMapper.toResponse(entity.region),
            parent = entity.parent?.let { toResponse(it) },
            createdDate = entity.createdDate,
            modifiedDate = entity.modifiedDate
        )
}

@Component
class EmployeeMapper(
    private val organizationMapper: OrganizationMapper
) {
    fun toEntity(req: EmployeeRequest, organization: Organization) =
        Employee(
            firstName = req.firstName,
            lastName = req.lastName,
            pinfl = req.pinfl,
            hireDate = req.hireDate,
            organization = organization
        )


    fun toResponse(entity: Employee): EmployeeResponse =
        EmployeeResponse(
            id = entity.id!!,
            firstName = entity.firstName,
            lastName = entity.lastName,
            pinfl = entity.pinfl,
            hireDate = entity.hireDate,
            organization = organizationMapper.toResponse(entity.organization),
            createdDate = entity.createdDate,
            modifiedDate = entity.modifiedDate
        )
}

@Component
class CalculationMapper(
    private val employeeMapper: EmployeeMapper,
    private val organizationMapper: OrganizationMapper
) {

    fun toEntity(
        req: CalculationRequest,
        employee: Employee,
        organization: Organization
    ) = CalculationTable(
        employee = employee,
        organization = organization,
        amount = req.amount,
        rate = req.rate,
        date = req.date,
        calculationType = req.calculationType
    )

    fun toResponse(entity: CalculationTable) = CalculationResponse(
        id = entity.id!!,
        employee = employeeMapper.toResponse(entity.employee),
        organization = organizationMapper.toResponse(entity.organization),
        amount = entity.amount,
        rate = entity.rate,
        date = entity.date,
        calculationType = entity.calculationType,
        createdDate = entity.createdDate,
        modifiedDate = entity.modifiedDate
    )
}


