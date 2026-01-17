package mishal.restapi.controller;


import mishal.restapi.entity.Course;
import mishal.restapi.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3001")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/home")
    public String home(){
        return "Welcome to courses application";
    }

    //get the courses

    @GetMapping("/courses")
    public List<Course> getCourses(){

        return this.courseService.getCourses();

    }

    //get course by id

    @GetMapping("/courses/{courseId}")
    public Course getCourseById(@PathVariable String courseId) {
        return this.courseService.getCourseById(Long.parseLong(courseId));
    }

    //add a new course
    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course) {
        return this.courseService.addCourse(course);

    }

    //update a course
    @PutMapping("/courses")
    public Course updateCourse( @RequestBody Course course) {
        return this.courseService.updateCourse(course);
    }

    //delete a course
    @DeleteMapping("/courses/{courseId}")
    public ResponseEntity<HttpStatus>deleteCourse(@PathVariable String courseId) {

        try{
            this.courseService.deleteCourse(Long.parseLong(courseId));
            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }



}
