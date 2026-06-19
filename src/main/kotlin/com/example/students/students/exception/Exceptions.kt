package com.example.students.students.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.NOT_FOUND)
class StudentNotFoundException(message: String) : RuntimeException(message)

@ResponseStatus(HttpStatus.NOT_FOUND)
class ProfessorNotFound(message: String) : RuntimeException(message)

@ResponseStatus(HttpStatus.NOT_FOUND)
class SubjectNotFound(message: String) : RuntimeException(message)

@ResponseStatus(HttpStatus.NOT_FOUND)
class EnrollmentNotFound(message: String) : RuntimeException(message)

@ResponseStatus(HttpStatus.BAD_REQUEST)
class BlankNameException(message: String) : RuntimeException(message)