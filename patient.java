class Patient {
    void bill() {
        System.out.println("Bill = 2000");
    }
}

class InPatient extends Patient {
    void bill() {
        System.out.println("Bill = 5000");
    }
}

public class patient {
    public static void main(String args[]) {
        Patient p = new InPatient();
        p.bill();
    }
}