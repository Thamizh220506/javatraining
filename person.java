class Person
{
    String name;

    Person(String name)
    {
        this.name = name;
    }

    void display()
    {
        System.out.println("Name: " + name);
    }
}

class Student extends Person
{
    String dept;

    Student(String name, String dept)
    {
        super(name);
        this.dept = dept;
    }

    void display()
    {
        super.display();
        System.out.println("Department: " + dept);
    }
}

public class person
{
    public static void main(String args[])
    {
        Person p = new Student("Maha", "CSE");
        p.display();
    }
}