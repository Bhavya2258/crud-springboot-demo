package com.example.crudSpringBootDemo.controller;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.services.StudentServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentServices studentServices;
    public StudentController(StudentServices studentServices) {
        this.studentServices = studentServices;
    }

   @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student createStudent =studentServices.createStudent(student);
        return ResponseEntity.ok(createStudent);
   }

   @GetMapping("/get")
   public ResponseEntity<Student> getStudent(@RequestParam Long id) {
        Student studentResp = studentServices.getStudent(id);

        if(studentResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
   }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentList = studentServices.getAllStudent();

        if(studentList == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestParam Long id ,  @RequestBody Student student) {
        Student studentResp = studentServices.updateStudent(id, student);

        if (studentResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Boolean> deleteStudent(@RequestParam Long id) {
        Boolean deleted = studentServices.deleteStudent(id);
        if(!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(false );
        }
        else{
            return ResponseEntity.status(HttpStatus.OK).body(true);
        }
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteStudentSoft(@RequestParam Long id) {
        Boolean isDeleted = studentServices.deleteStudentSoftly(id);
        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }
}
