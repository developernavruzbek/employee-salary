package org.example.employeesalary

import org.springframework.context.i18n.LocaleContextHolder
import org.springframework.context.support.ResourceBundleMessageSource
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import kotlin.code

@ControllerAdvice
class ExceptionHandler(private val errorMessageSource: ResourceBundleMessageSource) {

    @ExceptionHandler(DemoExceptionHandler::class)
    fun handleAccountException(exception: DemoExceptionHandler): ResponseEntity<BaseMessage> {
        return ResponseEntity.badRequest().body(exception.getErrorMessage(errorMessageSource))
    }
}

sealed class DemoExceptionHandler() : RuntimeException() {
    abstract fun errorCode(): ErrorCodes
    open fun getArguments(): Array<Any?>? = null


    fun getErrorMessage(resourceBundleMessageSource: ResourceBundleMessageSource): BaseMessage {
        val message = try {
            resourceBundleMessageSource.getMessage(
                errorCode().name, getArguments(), LocaleContextHolder.getLocale()
            )
        } catch (e: Exception) {
            e.message
        }

        return BaseMessage(errorCode().code, message)
    }
}
class RegionNameAlreadyExistsException: DemoExceptionHandler() {
    override fun errorCode() = ErrorCodes.REGION_NAME_ALREADY_EXISTS
}

class RegionNotFoundException: DemoExceptionHandler() {
    override fun errorCode() = ErrorCodes.REGION_NOT_FOUND_EXCEPTION
}
class OrganizationNotFoundException: DemoExceptionHandler() {
    override fun errorCode() = ErrorCodes.ORGANIZATION_NOT_FOUND
}

class OrganizationNameAlreadyExistsException: DemoExceptionHandler() {
    override fun errorCode() = ErrorCodes.ORGANIZATION_NAME_ALREADY_EXISTS
}
class EmployeePinflExistsException : DemoExceptionHandler() {
    override fun errorCode() = ErrorCodes.EMPLOYEE_PINFL_EXISTS
}

class EmployeeNotFoundException : DemoExceptionHandler() {
    override fun errorCode() = ErrorCodes.EMPLOYEE_NOT_FOUND
}


class CalculationNotFoundException : DemoExceptionHandler() {
    override fun errorCode() = ErrorCodes.CALCULATION_NOT_FOUND
}