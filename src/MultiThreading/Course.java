package MultiThreading;

public class Course {
    String name;
    int seatAvailable;

    public Course(String name, int seatAvailable) {
        this.name = name;
        this.seatAvailable = seatAvailable;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSeatAvailable() {
        return seatAvailable;
    }

    public void setSeatAvailable(int seatAvailable) {
        this.seatAvailable = seatAvailable;
    }
}