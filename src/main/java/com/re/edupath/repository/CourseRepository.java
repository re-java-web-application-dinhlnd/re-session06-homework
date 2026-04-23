package com.re.edupath.repository;

import com.re.edupath.model.Course;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course("IELTS-6.5", "IELTS Masterclass 6.5", "Lộ trình cam kết 6.5 đầu ra", "Intermediate", 6500000.0, LocalDate.of(2025, 5, 10), "3 tháng", "Mr. John Doe", 20, 20));
        courses.add(new Course("TOEIC-500", "TOEIC Basic 500+", "Khóa học TOEIC dành cho người mất gốc", "Beginner", 3000000.0, LocalDate.of(2025, 6, 1), "2 tháng", "Ms. Jane Smith", 10, 25));
        courses.add(new Course("IELTS-8.0", "IELTS Advanced 8.0+", "Luyện thi chuyên sâu kỹ năng Writing và Speaking", "Advanced", 8000000.0, LocalDate.of(2025, 7, 15), "4 tháng", "Mr. Robert Lee", 5, 15));
        courses.add(new Course("COM-ENG", "Giao Tiếp Phản Xạ", "Tiếng Anh giao tiếp công sở 1 kèm 1", "Beginner", 5000000.0, LocalDate.of(2025, 5, 20), "3 tháng", "Ms. Emily", 0, 15));
        courses.add(new Course("BUS-ENG", "Business English", "Tiếng anh thương mại nâng cao", "Intermediate", 5500000.0, LocalDate.of(2025, 8, 10), "2.5 tháng", "Mr. David", 12, 20));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(String id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst();
    }

    public void update(Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(course.getId())) {
                courses.set(i, course);
                return;
            }
        }
    }

    public void deleteById(String id) {
        courses.removeIf(course -> course.getId().equals(id));
    }
}
