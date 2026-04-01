package com.klu.springrestcrud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        return new ResponseEntity<>(service.addCourse(course),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getCourses() {
        return new ResponseEntity<>(service.getAllCourses(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable int id) {
        Course c = service.getCourseById(id);
        if (c == null)
            return new ResponseEntity<>("Course Not Found",
                    HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(c, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable int id,
            @RequestBody Course course) {

        Course updated = service.updateCourse(id, course);

        if (updated == null)
            return new ResponseEntity<>("Course Not Found",
                    HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id) {

        if (service.deleteCourse(id))
            return new ResponseEntity<>("Course Deleted",
                    HttpStatus.OK);

        return new ResponseEntity<>("Course Not Found",
                HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> searchCourse(
            @PathVariable String title) {

        return new ResponseEntity<>(service.searchByTitle(title),
                HttpStatus.OK);
    }
}
