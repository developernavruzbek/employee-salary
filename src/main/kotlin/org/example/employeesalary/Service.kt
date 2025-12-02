package org.example.employeesalary

import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service

interface RegionService {

    fun create(req: RegionRequest)

    fun update(id: Long, req: RegionUpdate)

    fun get(id: Long): RegionResponse

    fun getAll(): List<RegionResponse>

    fun delete(id: Long)
}

@Service
class RegionServiceImpl(
    private val repository: RegionRepository,
    private val mapper: RegionMapper
) : RegionService {

    override fun create(req: RegionRequest) {
        if (repository.existsByName(req.name)) {
            throw RegionNameAlreadyExistsException()
        }
      repository.save(mapper.toEntity(req))

    }

    override fun update(id: Long, req: RegionUpdate) {
        val region = repository.findByIdAndDeletedFalse(id)
            ?: throw RegionNotFoundException()

        req.name?.let { region.name = it }

        repository.save(region)
    }


    override fun get(id: Long): RegionResponse {
       return mapper.toResponse(
            repository.findByIdAndDeletedFalse(id)
                ?:throw RegionNotFoundException()
        )
    }

    override fun getAll(): List<RegionResponse> {
      return   repository.findAllNotDeleted().map {
            mapper.toResponse(it)
        }
    }


    override fun delete(id: Long) {
       repository.findByIdAndDeletedFalse(id)
           ?:throw RegionNotFoundException()
        repository.trash(id)

    }
}

interface OrganizationService {
    fun create(req: OrganizationRequest)
    fun update(id: Long, req: OrganizationUpdate)
    fun get(id: Long): OrganizationResponse
    fun getAll(): List<OrganizationResponse>
    fun delete(id: Long)
}

@Service
class OrganizationServiceImpl(
    private val repository: OrganizationRepository,
    private val regionRepository: RegionRepository,
    private val mapper: OrganizationMapper
) : OrganizationService {

    override fun create(req: OrganizationRequest) {
        val region = regionRepository.findByIdAndDeletedFalse(req.regionId)
            ?: throw RegionNotFoundException()


        if (repository.existsByNameAndRegionId(req.name, req.regionId))
            throw OrganizationNameAlreadyExistsException()

        val parent = req.parentId?.let { repository.findByIdAndDeletedFalse(it) }
        repository.save(mapper.toEntity(req, region, parent))
    }

    override fun update(id: Long, req: OrganizationUpdate) {
        val org = repository.findByIdAndDeletedFalse(id)
            ?: throw OrganizationNotFoundException()

        req.name?.let {
            org.name = it
        }

        req.regionId?.takeIf { it > 0 }?.let {
            val region = regionRepository.findByIdAndDeletedFalse(it)
                ?: throw RegionNotFoundException()
            org.region = region
        }

        req.parentId?.takeIf { it > 0 }?.let {
            val parent = repository.findByIdAndDeletedFalse(it)
                ?: throw OrganizationNotFoundException()
            org.parent = parent
        }

        repository.save(org)
    }


    override fun get(id: Long): OrganizationResponse =
        repository.findByIdAndDeletedFalse(id)?.let { mapper.toResponse(it) }
            ?: throw OrganizationNotFoundException()


    override fun getAll(): List<OrganizationResponse> =
        repository.findAllNotDeleted().map { mapper.toResponse(it) }


    override fun delete(id: Long) {
        repository.findByIdAndDeletedFalse(id) ?: throw OrganizationNotFoundException()
        repository.trash(id)
    }

}

interface EmployeeService {
    fun create(req: EmployeeRequest)
    fun update(id: Long, req: EmployeeUpdate)
    fun get(id: Long): EmployeeResponse
    fun getAll(): List<EmployeeResponse>
    fun delete(id: Long)
}

@Service
class EmployeeServiceImpl(
    private val repository: EmployeeRepository,
    private val orgRepository: OrganizationRepository,
    private val mapper: EmployeeMapper
) : EmployeeService {

    override fun create(req: EmployeeRequest) {

        val org = orgRepository.findByIdAndDeletedFalse(req.organizationId)
            ?: throw OrganizationNotFoundException()
        repository.save(mapper.toEntity(req, org))
    }

    override fun update(id: Long, req: EmployeeUpdate) {
        val employee = repository.findByIdAndDeletedFalse(id)
            ?: throw EmployeeNotFoundException()

        req.firstName?.let { employee.firstName = it }
        req.lastName?.let { employee.lastName = it }
        req.hireDate?.let { employee.hireDate = it }
        req.pinfl?.let { employee.pinfl = it }
        req.organizationId?.takeIf { it>0}?.let {
            val org = orgRepository.findByIdAndDeletedFalse(it)
                ?: throw OrganizationNotFoundException()
            employee.organization = org
        }

        repository.save(employee)
    }

    override fun get(id: Long): EmployeeResponse =
        repository.findByIdAndDeletedFalse(id)?.let { mapper.toResponse(it) }
            ?: throw EmployeeNotFoundException()

    override fun getAll(): List<EmployeeResponse> =
        repository.findAllNotDeleted().map { mapper.toResponse(it) }

    override fun delete(id: Long) {
        repository.findByIdAndDeletedFalse(id) ?: throw EmployeeNotFoundException()
        repository.trash(id)
    }
}
interface CalculationService {

    fun create(req: CalculationRequest)
    fun update(id: Long, req: CalculationUpdate)
    fun get(id: Long): CalculationResponse
    fun getAll(): List<CalculationResponse>
    fun delete(id: Long)
}

@Service
class CalculationServiceImpl(
    private val repository: CalculationRepository,
    private val employeeRepo: EmployeeRepository,
    private val orgRepo: OrganizationRepository,
    private val mapper: CalculationMapper
) : CalculationService {


    override fun create(req: CalculationRequest) {
        val emp = employeeRepo.findByIdAndDeletedFalse(req.employeeId)
            ?: throw EmployeeNotFoundException()

        val org = orgRepo.findByIdAndDeletedFalse(req.organizationId)
            ?: throw OrganizationNotFoundException()

        repository.save(mapper.toEntity(req, emp, org))
    }


    override fun update(id: Long, req: CalculationUpdate) {
        val calc = repository.findByIdAndDeletedFalse(id)
            ?: throw CalculationNotFoundException()

        req.amount?.let { calc.amount = it }
        req.rate?.let { calc.rate = it }
        req.date?.let { calc.date = it }


        req.organizationId?.takeIf { it>0}?.let {
            val org = orgRepo.findByIdAndDeletedFalse(it)
                ?: throw OrganizationNotFoundException()
            calc.organization = org
        }

        req.calculationType?.let { calc.calculationType = it }

        repository.save(calc)
    }


    override fun get(id: Long): CalculationResponse =
        repository.findByIdAndDeletedFalse(id)?.let { mapper.toResponse(it) }
            ?: throw CalculationNotFoundException()


    override fun getAll(): List<CalculationResponse> =
        repository.findAllNotDeleted().map { mapper.toResponse(it) }


    override fun delete(id: Long) {
        repository.findByIdAndDeletedFalse(id)
            ?: throw CalculationNotFoundException()

        repository.trash(id)
    }
}


interface StatsService {
    fun getHighRateEmployees(year: Int, month: Int, minRate: Double): List<HighRateEmployeeStatsResponse>
    fun getMultiRegionEmployees(year: Int, month: Int): List<MultiRegionEmployeeStatsResponse>
    fun getOrganizationMonthlyStats(
        organizationId: Long,
        year: Int,
        month: Int
    ): List<OrganizationMonthlyStatsResponse>

    fun getEmployeesWithVacation(year: Int, month: Int): List<EmployeeVacationStatsResponse>


}

@Service
class StatsServiceImpl(
    private val calculationRepository: CalculationRepository,
    private val employeeMapper: EmployeeMapper,
    private val organizationMapper: OrganizationMapper,
    private val organizationRepository: OrganizationRepository
) : StatsService {



    override fun getHighRateEmployees(year: Int, month: Int, minRate: Double): List<HighRateEmployeeStatsResponse> {
        return calculationRepository.getHighRateEmployees(year, month, minRate).map {
            HighRateEmployeeStatsResponse(
                pinfl = it[0] as String,
                fullName = it[1] as String,
                totalRate = (it[2] as? Number)?.toDouble() ?: 0.0,
                totalAmount = (it[3] as? Number)?.toDouble() ?: 0.0
            )
        }
    }

    override fun getMultiRegionEmployees(year: Int, month: Int): List<MultiRegionEmployeeStatsResponse> {
        return calculationRepository.getMultiRegionEmployees(year, month).map {
            MultiRegionEmployeeStatsResponse(
                pinfl = it[0] as String,
                fullName = it[1] as String,
                totalOrganizations = (it[2] as Long),
                totalSalary = it[3] as Double
            )
        }

    }



    override fun getOrganizationMonthlyStats(
        organizationId: Long,
        year: Int,
        month: Int
    ): List<OrganizationMonthlyStatsResponse> {

        val orgIds = organizationRepository.getAllOrgIds(organizationId)

        return calculationRepository
            .getOrganizationMonthlyStatsByOrgIds(orgIds, year, month)
            .map {
                OrganizationMonthlyStatsResponse(
                    employee = employeeMapper.toResponse(it[0] as Employee),
                    organization = organizationMapper.toResponse(it[1] as Organization),
                    averageSalary = it[2] as Double
                )
            }
    }




    override fun getEmployeesWithVacation(
        year: Int,
        month: Int
    ): List<EmployeeVacationStatsResponse> {
        return calculationRepository.getEmployeesWithVacation(year, month).map {
            EmployeeVacationStatsResponse(
                employee = employeeMapper.toResponse(it[0] as Employee),
                organization = organizationMapper.toResponse(it[1] as Organization),
                salaryAmount = (it[2] as? Number)?.toDouble() ?: 0.0,
                vacationAmount = (it[3] as? Number)?.toDouble() ?: 0.0
            )
        }
    }
}




