package Homework3_v7;

public class Main {
    static void main() {
        Payment w1 = new CreditCardPayment();
        Payment w2 = new CashPayment();
        Payment w3 = new PayPalPayment();

        w1.pay();
        w1.showPaymentInfo();
        System.out.println("*******");

        w2.pay();
        w2.showPaymentInfo();
        System.out.println("*******");

        w3.pay();
        w3.showPaymentInfo();
        System.out.println("*******");
    }
}
