package com.student.service;

import com.student.model.Student;
import com.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() { return studentRepository.findAll(); }

    public Student saveStudent(Student student) { return studentRepository.save(student); }

    public Student updateStudent(Long id, Student details) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student != null) {
            student.setName(details.getName());
            student.setEmail(details.getEmail());
            student.setCourse(details.getCourse());
            return studentRepository.save(student);
        }
        return null;
    }

    public void deleteStudent(Long id) { studentRepository.deleteById(id); }
}
