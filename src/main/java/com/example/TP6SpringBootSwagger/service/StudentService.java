package com.example.TP6SpringBootSwagger.service;

import com.example.TP6SpringBootSwagger.entity.Student;
import com.example.TP6SpringBootSwagger.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student save(Student s) {
        return studentRepository.save(s);
    }

    public boolean delete(int id) {
        Optional<Student> opt = studentRepository.findById(id);
        if (opt.isPresent()) {
            studentRepository.delete(opt.get());
            return true;
        }
        return false;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public long countStudents() {
        return studentRepository.count();
    }

    public Collection<Object[]> findNbrStudentByYear() {
        return studentRepository.findNbrStudentByYear();
    }
}
