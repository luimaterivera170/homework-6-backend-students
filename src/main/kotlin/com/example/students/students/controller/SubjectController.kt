package com.example.students.students.controller

import com.example.students.students.dto.SubjectRequest
import com.example.students.students.dto.SubjectResponse
import com.example.students.students.service.SubjectService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/subjects")
class SubjectController(private val subjectService: SubjectService) {

    @GetMapping
    fun getAllSubjects(): List<SubjectResponse> = subjectService.findAll()

    @GetMapping("/{id}")
    fun getSubjectById(@PathVariable id: Long): SubjectResponse = subjectService.findById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createSubject(@RequestBody request: SubjectRequest): SubjectResponse = subjectService.save(request)

    @PutMapping("/{id}")
    fun updateSubject(
        @PathVariable id: Long,
        @RequestBody request: SubjectRequest
    ): SubjectResponse = subjectService.update(id, request)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteSubject(@PathVariable id: Long) = subjectService.delete(id)
}