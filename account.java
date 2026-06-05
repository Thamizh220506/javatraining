class Account {
    void interest() {
        System.out.println("Interest = 0");
    }
}

class SavingsAccount extends Account {
    void interest() {
        System.out.println("Interest = 500");
    }
}

public class account {
    public static void main(String args[]) {
        Account a = new SavingsAccount();
        a.interest();
    }
}