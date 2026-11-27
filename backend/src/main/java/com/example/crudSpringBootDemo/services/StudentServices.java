package com.example.crudSpringBootDemo.services;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServices {

    private final StudentRepository studentRepository;

    public StudentServices(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        student.setDeleted(false);
        return studentRepository.save(student);
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);
        return studentResp.orElse(null);
    }

    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return studentList;
    }

    public Student updateStudent(@PathVariable Long id , Student student) {
        Optional<Student> exiatingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(exiatingStudent.isEmpty()) {
            return null;
        }
        Student sveToUpdate = exiatingStudent.get();
        sveToUpdate.setName(student.getName());
        sveToUpdate.setAge(student.getAge());
        sveToUpdate.setRollNo(student.getRollNo());
        sveToUpdate.setEmail(student.getEmail());
        sveToUpdate.setSubject(student.getSubject() );
        sveToUpdate.setDeleted(false);
        return studentRepository.save(sveToUpdate);
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }

    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> exsitingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(exsitingStudent.isEmpty()) {
            return false;
        }
        Student sveToDelete = exsitingStudent.get();
        sveToDelete.setDeleted(true);
        studentRepository.save(sveToDelete);
        return true;
    }

}