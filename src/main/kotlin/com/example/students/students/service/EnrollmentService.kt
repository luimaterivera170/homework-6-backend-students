package com.example.students.students.service

import com.example.students.students.dto.EnrollmentRequest
import com.example.students.students.dto.EnrollmentResponse
import com.example.students.students.dto.EnrollmentUpdateStatusRequest
import com.example.students.students.exception.BlankNameException
import com.example.students.students.exception.EnrollmentNotFound
import com.example.students.students.exception.StudentNotFoundException
import com.example.students.students.exception.SubjectNotFound
import com.example.students.students.mapper.toEntity
import com.example.students.students.mapper.toResponse
import com.example.students.students.repository.EnrollmentRepository
import com.example.students.students.repository.StudentRepository
import com.example.students.students.repository.SubjectRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class EnrollmentService(
    private val enrollmentRepository: EnrollmentRepository,
    private val studentRepository: StudentRepository,
    private val subjectRepository: SubjectRepository
) {

    fun findAll(): List<EnrollmentResponse> =
        enrollmentRepository.findAll().map { it.toResponse() }

    fun findById(id: Long): EnrollmentResponse =
        enrollmentRepository.findById(id)
            .map { it.toResponse() }
            .orElseThrow { EnrollmentNotFound("No se encontró la inscripción con ID: $id") }

    @Transactional
    fun save(request: EnrollmentRequest): EnrollmentResponse {
        val student = studentRepository.findById(request.studentId)
            .orElseThrow { StudentNotFoundException("No se puede inscribir: No existe el estudiante con ID: ${request.studentId}") }

        val subject = subjectRepository.findById(request.subjectId)
            .orElseThrow { SubjectNotFound("No se puede inscribir: No existe la materia con ID: ${request.subjectId}") }

        val enrollment = request.toEntity(student, subject)
        return enrollmentRepository.save(enrollment).toResponse()
    }

    @Transactional
    fun updateStatus(id: Long, request: EnrollmentUpdateStatusRequest): EnrollmentResponse {
        if (request.status.isBlank()) {
            throw BlankNameException("El estado no puede estar en blanco")
        }
        val enrollment = enrollmentRepository.findById(id)
            .orElseThrow { EnrollmentNotFound("No se encontró la inscripción con ID: $id") }

        enrollment.status = request.status
        return enrollmentRepository.save(enrollment).toResponse()
    }

    @Transactional
    fun delete(id: Long) {
        if (!enrollmentRepository.existsById(id)) {
            throw EnrollmentNotFound("No se puede eliminar: no existe la inscripción con ID: $id")
        }
        enrollmentRepository.deleteById(id)
    }
}