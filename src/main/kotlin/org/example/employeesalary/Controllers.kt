package org.example.employeesalary

import jakarta.validation.Valid
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/regions")
class RegionController(
    private val regionService: RegionService
) {

    @PostMapping
    fun create(@Valid @RequestBody req: RegionRequest) = regionService.create(req)

    @PutMapping("/{id}")
    fun update(@Valid @PathVariable id: Long, @RequestBody req: RegionUpdate) = regionService.update(id, req)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): RegionResponse = regionService.get(id)

    @GetMapping
    fun getAll(): List<RegionResponse> = regionService.getAll()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long)  = regionService.delete(id)
}


@RestController
@RequestMapping("/api/organizations")
class OrganizationController(
    private val service: OrganizationService
) {

    @PostMapping
    fun create(@Valid @RequestBody req: OrganizationRequest) = service.create(req)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody req: OrganizationUpdate) = service.update(id, req)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): OrganizationResponse = service.get(id)

    @GetMapping
    fun getAll(): List<OrganizationResponse> = service.getAll()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = service.delete(id)
}

@RestController
@RequestMapping("/api/employees")
class EmployeeController(
    private val service: EmployeeService
) {

    @PostMapping
    fun create(@RequestBody req: EmployeeRequest) = service.create(req)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody req: EmployeeUpdate) = service.update(id, req)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): EmployeeResponse = service.get(id)

    @GetMapping
    fun getAll(): List<EmployeeResponse> = service.getAll()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = service.delete(id)
}

@RestController
@RequestMapping("/api/calculations")
class CalculationController(
    private val service: CalculationService
) {
    @PostMapping
    fun create(@RequestBody req: CalculationRequest) = service.create(req)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody req: CalculationUpdate) = service.update(id, req)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): CalculationResponse = service.get(id)

    @GetMapping
    fun getAll(): List<CalculationResponse> = service.getAll()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = service.delete(id)
}

@RestController
@RequestMapping("/api/stats")
class StatsController(
    private val statsService: StatsService
) {

    @GetMapping("/high-rate")
    fun getHighRateEmployees(@RequestParam year: Int, @RequestParam month: Int, @RequestParam minRate: Double
    ): List<HighRateEmployeeStatsResponse> {
        return statsService.getHighRateEmployees(year, month, minRate)
    }

    @GetMapping("/multi-region-employees")
    fun getMultiRegionEmployees(@RequestParam year: Int, @RequestParam month: Int
    ): List<MultiRegionEmployeeStatsResponse> {
        return statsService.getMultiRegionEmployees(year, month)
    }

    @GetMapping("/organization-monthly")
    fun getOrganizationMonthlyStats(@RequestParam organizationId: Long, @RequestParam year: Int, @RequestParam month: Int
    ): List<OrganizationMonthlyStatsResponse> {
        return statsService.getOrganizationMonthlyStats(organizationId, year, month)
    }

    @GetMapping("/vacation-employees")
    fun getEmployeesWithVacation(@RequestParam year: Int, @RequestParam month: Int
    ): List<EmployeeVacationStatsResponse> {
        return statsService.getEmployeesWithVacation(year, month)
    }

}



