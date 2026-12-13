package com.example.student.controller;

import com.example.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final Map<Integer, Student> students = new LinkedHashMap<>();

    // POST - add student
    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody Student student) {
        if (students.containsKey(student.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Student with ID " + student.getId() + " already exists");
        }
        students.put(student.getId(), student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // GET - all students
    @GetMapping
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    // GET - student by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable int id) {
        Student s = students.get(id);
        if (s == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        return ResponseEntity.ok(s);
    }

    // PUT - update student
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id, @RequestBody Student updated) {
        if (!students.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        updated.setId(id);
        students.put(id, updated);
        return ResponseEntity.ok(updated);
    }

    // DELETE - delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        if (students.remove(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        return ResponseEntity.ok("Student deleted successfully");
    }
}
