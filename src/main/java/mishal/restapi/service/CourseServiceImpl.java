package mishal.restapi.service;

import mishal.restapi.dao.CourseDao;
import mishal.restapi.entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseDao courseDao;



    @Override
    public List<Course> getCourses() {

        return courseDao.findAll();
    }

    @Override
    public Course getCourseById(long courseId) {

        return courseDao.getOne(courseId);
    }

    @Override
    public Course addCourse(Course course) {

        return  courseDao.save(course);
    }

    @Override
    public Course updateCourse(Course course) {

        return courseDao.save(course);
    }

    @Override
    public void deleteCourse(long courseId) {

        Course entity = courseDao.getOne(courseId);
        courseDao.delete(entity);

    }

}






//without dao lair(databse) we can handle like this also
//public class CourseServiceImpl implements CourseService {
//
//
//
//    List<Course> list;
//
//    public CourseServiceImpl(){
//        list = new ArrayList<>();
//        list.add(new Course(1L, "Java Core Course", "This is a basic course on Java Core", "http://localhost:8080/courses/1"));
//        list.add(new Course(2L, "Spring Boot Course", "This is a basic course on Spring Boot", "http://localhost:8080/courses/2"));
//        list.add(new Course(3L, "Angular Course", "This is a basic course on Angular", "http://localhost:8080/courses/3"));
//
//    }
//
//    @Override
//    public List<Course> getCourses() {
//
//        return list;
//    }
//
//    @Override
//    public Course getCourseById(long courseId) {
//        Course course = null;
//        for (Course c : list) {
//            if (c.getId().equals(String.valueOf(courseId))) {
//                course = c;
//                break;
//            }
//        }
//        return course;
//
//    }
//
//    @Override
//    public Course addCourse(Course course) {
//        list.add(course);
//        return course;
//
//    }
//
//    @Override
//    public Course updateCourse(Course course) {
//
//        list.forEach(c -> {
//            if (c.getId().equals(course.getId())) {
//                c.setTitle(course.getTitle());
//                c.setDescription(course.getDescription());
//                c.setUrl(course.getUrl());
//
//            }
//        });
//        return course;
//    }
//
//    @Override
//    public void deleteCourse(long courseId) {
//        Course courseToDelete = getCourseById(courseId);
//        if (courseToDelete != null) {
//            list.remove(courseToDelete);
//        }
//    }
//
//}
//
