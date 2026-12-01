
class PaymentBase {
    void processPayment() {
        System.out.println("Processing Payment...");
    }
}

class CreditCardPayment extends PaymentBase {
    @Override
    void processPayment() {
        System.out.println("Payment processed using Credit Card.");
    }
}

class MobileBankingPayment extends PaymentBase {
    @Override
    void processPayment() {
        System.out.println("Payment processed using Mobile Banking.");
    }
}

public class PaymentMethods {
    public static void main(String[] args) {

        PaymentBase p;

        p = new CreditCardPayment();
        p.processPayment();

        p = new MobileBankingPayment();
        p.processPayment();
    }
}

