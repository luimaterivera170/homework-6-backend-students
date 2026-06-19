package com.example.students.students.service

import com.example.students.students.dto.SubjectRequest
import com.example.students.students.dto.SubjectResponse
import com.example.students.students.exception.BlankNameException
import com.example.students.students.exception.ProfessorNotFound
import com.example.students.students.exception.SubjectNotFound
import com.example.students.students.mapper.toEntity
import com.example.students.students.mapper.toResponse
import com.example.students.students.repository.ProfessorRepository
import com.example.students.students.repository.SubjectRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class SubjectService(
    private val subjectRepository: SubjectRepository,
    private val professorRepository: ProfessorRepository
) {

    fun findAll(): List<SubjectResponse> =
        subjectRepository.findAll().map { it.toResponse() }

    fun findById(id: Long): SubjectResponse =
        subjectRepository.findById(id)
            .map { it.toResponse() }
            .orElseThrow { SubjectNotFound("No se encontró la materia con ID: $id") }

    @Transactional
    fun save(request: SubjectRequest): SubjectResponse {
        if (request.name.isBlank() || request.code.isBlank()) {
            throw BlankNameException("El nombre y el código de la materia no pueden estar en blanco")
        }
        val professor = professorRepository.findById(request.professorId)
            .orElseThrow { ProfessorNotFound("No se puede crear la materia: No existe el profesor con ID: ${request.professorId}") }

        val subject = request.toEntity(professor)
        return subjectRepository.save(subject).toResponse()
    }

    @Transactional
    fun update(id: Long, request: SubjectRequest): SubjectResponse {
        if (request.name.isBlank() || request.code.isBlank()) {
            throw BlankNameException("El nombre y el código de la materia no pueden estar en blanco")
        }
        val subject = subjectRepository.findById(id)
            .orElseThrow { SubjectNotFound("No se encontró la materia con ID: $id") }

        val professor = professorRepository.findById(request.professorId)
            .orElseThrow { ProfessorNotFound("No se puede actualizar la materia: No existe el profesor con ID: ${request.professorId}") }

        subject.name = request.name
        subject.code = request.code
        subject.professor = professor

        return subjectRepository.save(subject).toResponse()
    }

    @Transactional
    fun delete(id: Long) {
        if (!subjectRepository.existsById(id)) {
            throw SubjectNotFound("No se puede eliminar: no existe la materia con ID: $id")
        }
        subjectRepository.deleteById(id)
    }
}