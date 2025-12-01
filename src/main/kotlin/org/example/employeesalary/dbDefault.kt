package org.example.employeesalary

import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import java.time.LocalDate
/*
@Component
class DatabaseSeeder(
    private val regionRepository: RegionRepository,
    private val organizationRepository: OrganizationRepository,
    private val employeeRepository: EmployeeRepository,
    private val calculationRepository: CalculationRepository
) : CommandLineRunner {

    override fun run(vararg args: String?) {

        val toshkent = regionRepository.save(Region(name = "Toshkent"))
        val samarkand = regionRepository.save(Region(name = "Samarqand"))
        val andijon = regionRepository.save(Region(name = "Andijon"))


        val itDept = organizationRepository.save(
            Organization(name = "IT Department", region = toshkent)
        )
        val hrDept = organizationRepository.save(
            Organization(name = "HR Department", region = samarkand)
        )
        val financeDept = organizationRepository.save(
            Organization(name = "Finance", region = andijon)
        )

        val employee1 = employeeRepository.save(
            Employee(
                firstName = "Navruzbek",
                lastName = "Xolmatov",
                pinfl = "12345678901234",
                hireDate = LocalDate.of(2022, 1, 1),
                organization = itDept
            )
        )

        val employee2 = employeeRepository.save(
            Employee(
                firstName = "Ali",
                lastName = "Valiyev",
                pinfl = "23456789012345",
                hireDate = LocalDate.of(2021, 6, 15),
                organization = hrDept
            )
        )

        val employee3 = employeeRepository.save(
            Employee(
                firstName = "Sara",
                lastName = "Karimova",
                pinfl = "34567890123456",
                hireDate = LocalDate.of(2023, 3, 10),
                organization = financeDept
            )
        )

        calculationRepository.save(
            CalculationTable(
                employee = employee1,
                organization = itDept,
                amount = 5500000.0,
                rate = 160.0,
                date = LocalDate.of(2025, 1, 31),
                calculationType = CalculationType.SALARY
            )
        )

        calculationRepository.save(
            CalculationTable(
                employee = employee1,
                organization = itDept,
                amount = 1500000.0,
                rate = 0.0,
                date = LocalDate.of(2025, 1, 31),
                calculationType = CalculationType.VACATION
            )
        )

        calculationRepository.save(
            CalculationTable(
                employee = employee2,
                organization = hrDept,
                amount = 6200000.0,
                rate = 170.0,
                date = LocalDate.of(2025, 1, 31),
                calculationType = CalculationType.SALARY
            )
        )

        calculationRepository.save(
            CalculationTable(
                employee = employee2,
                organization = hrDept,
                amount = 2000000.0,
                rate = 0.0,
                date = LocalDate.of(2025, 1, 31),
                calculationType = CalculationType.VACATION
            )
        )

        calculationRepository.save(
            CalculationTable(
                employee = employee3,
                organization = financeDept,
                amount = 5000000.0,
                rate = 150.0,
                date = LocalDate.of(2025, 1, 31),
                calculationType = CalculationType.SALARY
            )
        )

        println("Database seeding completed successfully!")
    }
}

 */
