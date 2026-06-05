class Course {
    void info() {
        System.out.println("Course");
    }
}

class OnlineCourse extends Course {
    void info() {
        System.out.println("Online Course");
    }
}

public class course {
    public static void main(String args[]) {
        Course c = new OnlineCourse();
        c.info();
    }
}