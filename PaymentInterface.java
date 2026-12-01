
interface Payment {
    void processPayment(double amount);
}

class CreditCardPayment implements Payment {

    public void processPayment(double amount) {
        System.out.println("Payment processed using Credit Card: " + amount);
    }
}

class MobileBankingPayment implements Payment {

    public void processPayment(double amount) {
        System.out.println("Payment processed using Mobile Banking: " + amount);
    }
}

public class PaymentInterface {

    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment();
        Payment p2 = new MobileBankingPayment();

        p1.processPayment(5000);
        p2.processPayment(3000);
    }
}
