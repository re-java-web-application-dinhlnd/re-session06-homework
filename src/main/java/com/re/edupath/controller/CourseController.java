package com.re.edupath.controller;

import com.re.edupath.model.Course;
import com.re.edupath.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/list")
    public String searchCourses(
            @RequestParam(name = "level", required = false, defaultValue = "") String level,
            @RequestParam(name = "maxFee", required = false) Double maxFee,
            Model model) {

        List<Course> courses = courseService.filterCourses(level, maxFee);
        model.addAttribute("courses", courses);
        model.addAttribute("selectedLevel", level);
        model.addAttribute("selectedMaxFee", maxFee);

        return "course/list";
    }

    @GetMapping("/detail/{id}")
    public String showCourseDetail(@PathVariable("id") String id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/course/list";
        }
        model.addAttribute("course", course);
        return "course/detail";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/course/list";
        }
        model.addAttribute("course", course);
        return "course/form";
    }

    @PostMapping("/update")
    public String updateCourse(@ModelAttribute("course") Course courseData) {
        courseService.updateCourse(courseData);
        return "redirect:/course/list";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (!isDeleted) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể hủy khóa học đã có học viên đăng ký");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Đã hủy khóa học thành công");
        }
        return "redirect:/course/list";
    }
}
