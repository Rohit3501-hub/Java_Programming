package MultiThreading;

import com.univerityportal.Student;

public class StudentThread extends Thread{
    private CourseService courseService;

    public StudentThread(CourseService courseService){
        this.courseService = courseService;
    }
    @Override
    public void run(){
        courseService.ragisterForCourse();
    }
}
