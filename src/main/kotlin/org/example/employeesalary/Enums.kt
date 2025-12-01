package org.example.employeesalary

enum class CalculationType {
    SALARY,
    PENSION,
    AWARD,
    VACATION
}

enum class ErrorCodes(val code: Long) {
    REGION_NAME_ALREADY_EXISTS(100),
    REGION_NOT_FOUND_EXCEPTION(101),
    ORGANIZATION_NOT_FOUND(102),
    ORGANIZATION_NAME_ALREADY_EXISTS(103),
    EMPLOYEE_PINFL_EXISTS(202),
    EMPLOYEE_NOT_FOUND(201),
    CALCULATION_NOT_FOUND(300)


}

