package com.example.students.students.service

import com.example.students.students.dto.ProfessorRequest
import com.example.students.students.dto.ProfessorResponse
import com.example.students.students.exception.BlankNameException
import com.example.students.students.exception.ProfessorNotFound
import com.example.students.students.mapper.toEntity
import com.example.students.students.mapper.toResponse
import com.example.students.students.repository.ProfessorRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ProfessorService(private val professorRepository: ProfessorRepository) {

    fun findAll(): List<ProfessorResponse> =
        professorRepository.findAll().map { it.toResponse() }

    fun findById(id: Long): ProfessorResponse =
        professorRepository.findById(id)
            .map { it.toResponse() }
            .orElseThrow { ProfessorNotFound("No se encontró el profesor con ID: $id") }

    @Transactional
    fun save(request: ProfessorRequest): ProfessorResponse {
        if (request.name.isBlank()) {
            throw BlankNameException("El nombre del profesor no puede estar en blanco")
        }
        return professorRepository.save(request.toEntity()).toResponse()
    }

    @Transactional
    fun update(id: Long, request: ProfessorRequest): ProfessorResponse {
        if (request.name.isBlank()) {
            throw BlankNameException("El nombre del profesor no puede estar en blanco")
        }
        val professor = professorRepository.findById(id)
            .orElseThrow { ProfessorNotFound("No se encontró el profesor con ID: $id") }

        professor.name = request.name
        professor.email = request.email
        return professorRepository.save(professor).toResponse()
    }

    @Transactional
    fun delete(id: Long) {
        if (!professorRepository.existsById(id)) {
            throw ProfessorNotFound("No se puede eliminar: no existe el profesor con ID: $id")
        }
        professorRepository.deleteById(id)
    }
}