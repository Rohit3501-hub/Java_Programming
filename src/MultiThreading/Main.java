package MultiThreading;

public class Main {
    public static void main(String[] args) {
        Course course = new Course("Java", 1);

        CourseService courseService = new CourseService(course);
        StudentThread st1 = new StudentThread(courseService);

        StudentThread st2 = new StudentThread(courseService);

        st1.start();
        st2.start();


    }
}
