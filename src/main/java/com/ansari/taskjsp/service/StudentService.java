package com.ansari.taskjsp.service;

import com.ansari.taskjsp.model.Student;
import com.ansari.taskjsp.repo.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
    public Student getStudentById(Integer id) {
        return studentRepo.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
    }
    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }
    public Student updateStudent(Integer id, Student student) {
        Student s=new Student();
        if(studentRepo.existsById(id)) {
            s.setId(id);
            s.setName(student.getName());
            s.setAge(student.getAge());
            return studentRepo.save(s);
        }
        return null;
    }
    public void deleteStudent(Integer id) {
        studentRepo.deleteById(id);
    }
}
