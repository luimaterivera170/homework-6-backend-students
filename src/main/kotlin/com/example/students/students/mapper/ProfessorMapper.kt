package com.example.students.students.mapper

import com.example.students.students.dto.ProfessorRequest
import com.example.students.students.dto.ProfessorResponse
import com.example.students.students.entity.Professor

fun ProfessorRequest.toEntity(): Professor = Professor(
    name = this.name,
    email = this.email
)

fun Professor.toResponse(): ProfessorResponse = ProfessorResponse(
    id = this.id ?: 0L,
    name = this.name,
    email = this.email
)