package mishal.restapi.service;

import mishal.restapi.entity.Course;

import java.util.List;

public interface CourseService {
    //For lose couplinggg

    public List<Course> getCourses();

    public Course getCourseById(long courseId);

    public Course addCourse(Course course);

    public Course updateCourse(Course course);

    public void deleteCourse(long courseId);
}
