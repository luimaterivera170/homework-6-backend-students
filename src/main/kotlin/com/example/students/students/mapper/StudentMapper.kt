package com.example.students.students.mapper

import com.example.students.students.dto.StudentRequest
import com.example.students.students.dto.StudentResponse
import com.example.students.students.entity.Student

fun StudentRequest.toEntity(): Student = Student(
    name = this.name,
    email = this.email
)

fun Student.toResponse(): StudentResponse = StudentResponse(
    id = this.id ?: 0L,
    name = this.name,
    email = this.email
)