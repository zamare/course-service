package com.Project.Course.Service.service;

import com.Project.Course.Service.model.Course;
import com.Project.Course.Service.repo.CourseRepository;
import com.Project.Course.Service.exception.CourseNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public Course create(Course course) {
        return repo.save(course);
    }

    public List<Course> getAll() {
        return repo.findAll();
    }

    public Course getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found: " + id));
    }

    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }
}
