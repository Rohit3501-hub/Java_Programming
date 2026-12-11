package MultiThreading;

public class CourseService {
    private Course course;

    public CourseService(Course course){
        this.course=course;
    }
    public synchronized void ragisterForCourse(){
        try{
            if (course.getSeatAvailable() -1<0){
                throw new RuntimeException("Seat is not available");
            }course.setSeatAvailable(course.getSeatAvailable()-1);
            //Thread.sleep(1000);
            System.out.println("Seat is reserved for:" +Thread.currentThread().getName());
        }catch (Exception ex){
            System.out.println(ex);
            System.out.println("Exception message:"+ex.getMessage());
        }
    }
}
