package com.example.students.students.controller

import com.example.students.students.dto.ProfessorRequest
import com.example.students.students.dto.ProfessorResponse
import com.example.students.students.service.ProfessorService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/professors")
class ProfessorController(private val professorService: ProfessorService) {

    @GetMapping
    fun getAllProfessors(): List<ProfessorResponse> = professorService.findAll()

    @GetMapping("/{id}")
    fun getProfessorById(@PathVariable id: Long): ProfessorResponse = professorService.findById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createProfessor(@RequestBody request: ProfessorRequest): ProfessorResponse = professorService.save(request)

    @PutMapping("/{id}")
    fun updateProfessor(
        @PathVariable id: Long,
        @RequestBody request: ProfessorRequest
    ): ProfessorResponse = professorService.update(id, request)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteProfessor(@PathVariable id: Long) = professorService.delete(id)
}