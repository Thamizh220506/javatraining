class Patient
{
    void bill()
    {
        System.out.println("Patient Bill");
    }
}

class InPatient extends Patient
{
    void bill()
    {
        System.out.println("InPatient Bill = 5000");
    }
}

class OutPatient extends Patient
{
    void bill()
    {
        System.out.println("OutPatient Bill = 1000");
    }
}

public class HospitalBilling
{
    public static void main(String args[])
    {
        Patient p;

        p = new InPatient();
        p.bill();

        p = new OutPatient();
        p.bill();
    }
}