class Payment
{
    void process()
    {
        System.out.println("Payment Processing");
    }
}

class UpiPayment extends Payment
{
    void process()
    {
        System.out.println("UPI Payment");
    }
}

class CreditCardPayment extends Payment
{
    void process()
    {
        System.out.println("Credit Card Payment");
    }
}

public class PaymentGateway
{
    public static void main(String args[])
    {
        Payment p;

        p = new UpiPayment();
        p.process();

        p = new CreditCardPayment();
        p.process();
    }
}