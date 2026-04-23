package com.re.edupath.service;

import com.re.edupath.model.Course;
import com.re.edupath.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> filterCourses(String level, Double maxFee) {
        List<Course> allCourses = courseRepository.findAll();
        
        return allCourses.stream()
                .filter(course -> level == null || level.isEmpty() || course.getLevel().equalsIgnoreCase(level))
                .filter(course -> maxFee == null || course.getFee() <= maxFee)
                .collect(Collectors.toList());
    }

    public Course getCourseById(String id) {
        return courseRepository.findById(id).orElse(null);
    }

    public void updateCourse(Course courseData) {
        Course existingCourse = courseRepository.findById(courseData.getId()).orElse(null);
        if (existingCourse != null) {
            existingCourse.setFee(courseData.getFee());
            existingCourse.setStartDate(courseData.getStartDate());
            courseRepository.update(existingCourse);
        }
    }

    public boolean deleteCourse(String id) {
        Course existingCourse = courseRepository.findById(id).orElse(null);
        if (existingCourse != null) {
            if (existingCourse.getStudentCount() == 0) {
                courseRepository.deleteById(id);
                return true;
            }
        }
        return false;
    }
}
