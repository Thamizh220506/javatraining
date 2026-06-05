class Employee
{
    protected double salary;

    Employee(double salary)
    {
        this.salary = salary;
    }

    void calculateSalary()
    {
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee
{
    Manager(double salary)
    {
        super(salary);
    }

    void calculateSalary()
    {
        System.out.println("Manager Salary: " + (salary + 10000));
    }
}

public class employee
{
    public static void main(String args[])
    {
        Employee e = new Manager(50000);
        e.calculateSalary();
    }
}