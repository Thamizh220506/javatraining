class Employee
{
    void salary()
    {
        System.out.println("Employee Salary");
    }
}

class FullTimeEmployee extends Employee
{
    void salary()
    {
        System.out.println("Salary = 50000");
    }
}

class PartTimeEmployee extends Employee
{
    void salary()
    {
        System.out.println("Salary = 20000");
    }
}

public class EmployeeSalary
{
    public static void main(String args[])
    {
        Employee e;

        e = new FullTimeEmployee();
        e.salary();

        e = new PartTimeEmployee();
        e.salary();
    }
}