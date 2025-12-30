package com.example.course_management;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class CourseController {

    private List<Course> courses = new ArrayList<>();
    private int idCounter = 1;

    // POST – Add course
    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course) {
        course.setId(idCounter++);
        courses.add(course);
        return course;
    }

    // GET – View all courses
    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courses;
    }

    // PUT – Update course
    @PutMapping("/courses/{id}")
    public Course updateCourse(@PathVariable int id,
                               @RequestBody Course updatedCourse) {

        for (Course c : courses) {
            if (c.getId() == id) {
                c.setCourseName(updatedCourse.getCourseName());
                c.setDuration(updatedCourse.getDuration());
                return c;
            }
        }
        return null;
    }

    // DELETE – Remove course
    @DeleteMapping("/courses/{id}")
    public String deleteCourse(@PathVariable int id) {
        courses.removeIf(c -> c.getId() == id);
        return "Course deleted";
    }
}
