package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(int id){
        return studentRepository.findById(id).orElse(null);
    }

    @Override
public Student updateStudent(int id, Student newStudent) {
    // Fetch existing student
    Student oldStudent = studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

    // Update only if new values are NOT null
    if (newStudent.getName() != null && !newStudent.getName().isEmpty()) {
        oldStudent.setName(newStudent.getName());
    }

    if (newStudent.getEmail() != null && !newStudent.getEmail().isEmpty()) {
        oldStudent.setEmail(newStudent.getEmail());
    }

    if (newStudent.getCourse() != null && !newStudent.getCourse().isEmpty()) {
        oldStudent.setCourse(newStudent.getCourse());
    }

    if (newStudent.getAge() > 0) {
        oldStudent.setAge(newStudent.getAge());
    }

    return studentRepository.save(oldStudent);
}

    @Override
    public void deleteStudent(int id){
        studentRepository.deleteById(id);
    }

    @Override
    public Student getAllStudentById(int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
