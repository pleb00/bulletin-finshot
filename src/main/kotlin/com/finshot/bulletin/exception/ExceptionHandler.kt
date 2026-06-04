package com.finshot.bulletin.exception

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.MissingPathVariableException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleNotValid(
        ex: MethodArgumentNotValidException
    ): ResponseEntity<String> {
        val errors = ex.bindingResult.fieldErrors
            .joinToString("\n") {
                "${it.field}: ${it.defaultMessage}"
            }

        return ResponseEntity
            .badRequest()
            .body(errors)
    }


    @ExceptionHandler(IllegalStateException::class)
    fun handleIllegalState(
        ex: IllegalStateException
    ): ResponseEntity<String> {
        return ResponseEntity
            .badRequest()
            .body(ex.message)
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgument(
        ex: IllegalArgumentException
    ): ResponseEntity<String> {
        return ResponseEntity
            .badRequest()
            .body(ex.message)
    }

    @ExceptionHandler(NoSuchElementException::class)
    fun handleNotFound(
        ex: NoSuchElementException
    ): ResponseEntity<String> {
        return ResponseEntity
            .badRequest()
            .body(ex.message)
    }


}