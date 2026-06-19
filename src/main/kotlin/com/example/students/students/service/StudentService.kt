package com.example.students.students.service

import com.example.students.students.dto.StudentRequest
import com.example.students.students.dto.StudentResponse
import com.example.students.students.exception.BlankNameException
import com.example.students.students.exception.StudentNotFoundException
import com.example.students.students.mapper.toEntity
import com.example.students.students.mapper.toResponse
import com.example.students.students.repository.StudentRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class StudentService(private val studentRepository: StudentRepository) {

    fun findAll(): List<StudentResponse> {
        return studentRepository.findAll().map { it.toResponse() }
    }

    fun findById(id: Long): StudentResponse {
        return studentRepository.findById(id)
            .map { it.toResponse() }
            .orElseThrow { StudentNotFoundException("No se encontró el estudiante con ID: $id") }
    }

    @Transactional
    fun save(request: StudentRequest): StudentResponse {
        if (request.name.isBlank()) {
            throw BlankNameException("El nombre no puede estar en blanco")
        }
        val entity = request.toEntity()
        return studentRepository.save(entity).toResponse()
    }

    @Transactional
    fun update(id: Long, request: StudentRequest): StudentResponse {
        if (request.name.isBlank()) {
            throw BlankNameException("El nombre no puede estar en blanco")
        }
        val student = studentRepository.findById(id)
            .orElseThrow { StudentNotFoundException("No se encontró el estudiante con ID: $id") }

        student.name = request.name
        student.email = request.email
        return studentRepository.save(student).toResponse()
    }

    @Transactional
    fun delete(id: Long) {
        if (!studentRepository.existsById(id)) {
            throw StudentNotFoundException("No existe el estudiante con ID: $id")
        }
        studentRepository.deleteById(id)
    }
}