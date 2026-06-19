package com.example.students.students.mapper

import com.example.students.students.dto.SubjectRequest
import com.example.students.students.dto.SubjectResponse
import com.example.students.students.entity.Professor
import com.example.students.students.entity.Subject

fun SubjectRequest.toEntity(professor: Professor): Subject = Subject(
    name = this.name,
    code = this.code,
    professor = professor
)

fun Subject.toResponse(): SubjectResponse = SubjectResponse(
    id = this.id ?: 0L,
    name = this.name,
    code = this.code,
    professor = this.professor.toResponse()
)