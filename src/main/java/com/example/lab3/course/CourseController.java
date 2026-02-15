package com.example.lab3.course;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @PostMapping
    public Course createCourse(@RequestBody Course course){
        return courseRepository.save(course);
    }

    @GetMapping
    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id){
        return courseRepository.findById(id).map(course -> ResponseEntity.ok().body(course)).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course courseDetails){
        return courseRepository.findById(id).map(
                existingCourse -> {
                    existingCourse.setTitle(courseDetails.getTitle());
                    existingCourse.setDuration(courseDetails.getDuration());

                    return ResponseEntity.ok().body(courseRepository.save(existingCourse));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id){
        return courseRepository.findById(id).map(course -> {
            if(course.getDuration() != null && course.getDuration() > 40){
                return ResponseEntity.<String>badRequest().body("Cannot delete course with duration > 40 hours");
            }
            courseRepository.deleteById(id);
            return ResponseEntity.<Void>ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

}
