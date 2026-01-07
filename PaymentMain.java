
class Payment {

    void pay(double amount) {
        System.out.println("Payment of " + amount + " processed");
    }
}

class CreditCardPayment extends Payment {

   
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}


class UPIPayment extends Payment {

    
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

public class PaymentMain {
    public static void main(String[] args) {

      
        Payment payment;

        payment = new CreditCardPayment();
        payment.pay(500);

        payment = new UPIPayment();
        payment.pay(250);
    }
}
