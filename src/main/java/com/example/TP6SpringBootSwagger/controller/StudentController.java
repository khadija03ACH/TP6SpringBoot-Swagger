package com.example.TP6SpringBootSwagger.controller;

import com.example.TP6SpringBootSwagger.entity.Student;
import com.example.TP6SpringBootSwagger.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<Student> save(@RequestBody Student student) {
        Student saved = studentService.save(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean deleted = studentService.delete(id);
        if (deleted) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<Student>> findAll() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countStudent() {
        return ResponseEntity.ok(studentService.countStudents());
    }

    @GetMapping("/byYear")
    public ResponseEntity<Collection<Object[]>> findByYear() {
        return ResponseEntity.ok(studentService.findNbrStudentByYear());
    }
}
