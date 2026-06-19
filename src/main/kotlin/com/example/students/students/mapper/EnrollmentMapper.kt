package com.example.students.students.mapper

import com.example.students.students.dto.EnrollmentRequest
import com.example.students.students.dto.EnrollmentResponse
import com.example.students.students.entity.Enrollment
import com.example.students.students.entity.Student
import com.example.students.students.entity.Subject
import com.example.students.students.mapper.toResponse

fun EnrollmentRequest.toEntity(student: Student, subject: Subject): Enrollment = Enrollment(
    student = student,
    subject = subject
)

fun Enrollment.toResponse(): EnrollmentResponse = EnrollmentResponse(
    id = this.id ?: 0L,
    createdAt = this.createdAt,
    status = this.status,
    student = this.student.toResponse(),
    subject = this.subject.toResponse()
)