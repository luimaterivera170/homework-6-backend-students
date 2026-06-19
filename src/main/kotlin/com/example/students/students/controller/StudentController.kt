package com.example.students.students.controller

import com.example.students.students.dto.StudentRequest
import com.example.students.students.dto.StudentResponse
import com.example.students.students.service.StudentService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/students")
class StudentController(private val studentService: StudentService) {

    @GetMapping
    fun getAllStudents(): List<StudentResponse> {
        return studentService.findAll()
    }

    @GetMapping("/{id}")
    fun getStudentById(@PathVariable id: Long): StudentResponse {
        return studentService.findById(id)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createStudent(@RequestBody request: StudentRequest): StudentResponse {
        return studentService.save(request)
    }

    @PutMapping("/{id}")
    fun updateStudent(
        @PathVariable id: Long,
        @RequestBody request: StudentRequest
    ): StudentResponse {
        return studentService.update(id, request)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteStudent(@PathVariable id: Long) {
        studentService.delete(id)
    }
}