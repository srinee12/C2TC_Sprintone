package com.tnsif.studentservice.service;

import com.tnsif.studentservice.entity.Student;
import com.tnsif.studentservice.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return repo.findById(id);
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public Student updateStudent(Long id, Student updated) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setDepartment(updated.getDepartment());
                    existing.setEmail(updated.getEmail());
                    existing.setYearOfStudy(updated.getYearOfStudy());
                    existing.setCompanyName(updated.getCompanyName());
                    existing.setStatus(updated.getStatus());
                    existing.setCgpa(updated.getCgpa());
                    return repo.save(existing);
                })
                .orElseGet(() -> {
                    updated.setId(id);
                    return repo.save(updated);
                });
    }

    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}