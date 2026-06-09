class Course
{
    void benefits()
    {
        System.out.println("Course Benefits");
    }
}

class LiveCourse extends Course
{
    void benefits()
    {
        System.out.println("Live Course: Doubt Support");
    }
}

class RecordedCourse extends Course
{
    void benefits()
    {
        System.out.println("Recorded Course: Lifetime Access");
    }
}

class CertificationCourse extends Course
{
    void benefits()
    {
        System.out.println("Certification Included");
    }
}

public class OnlineLearning
{
    public static void main(String args[])
    {
        Course c;

        c = new LiveCourse();
        c.benefits();

        c = new RecordedCourse();
        c.benefits();

        c = new CertificationCourse();
        c.benefits();
    }
}