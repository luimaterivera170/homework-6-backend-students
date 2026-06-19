package com.example.students.students.controller

import com.example.students.students.dto.EnrollmentRequest
import com.example.students.students.dto.EnrollmentResponse
import com.example.students.students.dto.EnrollmentUpdateStatusRequest
import com.example.students.students.service.EnrollmentService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/enrollments")
class EnrollmentController(private val enrollmentService: EnrollmentService) {

    @GetMapping
    fun getAllEnrollments(): List<EnrollmentResponse> = enrollmentService.findAll()

    @GetMapping("/{id}")
    fun getEnrollmentById(@PathVariable id: Long): EnrollmentResponse = enrollmentService.findById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createEnrollment(@RequestBody request: EnrollmentRequest): EnrollmentResponse = enrollmentService.save(request)

    @PutMapping("/{id}")
    fun updateEnrollmentStatus(
        @PathVariable id: Long,
        @RequestBody request: EnrollmentUpdateStatusRequest
    ): EnrollmentResponse = enrollmentService.updateStatus(id, request)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteEnrollment(@PathVariable id: Long) = enrollmentService.delete(id)
}