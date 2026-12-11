package Homework3_v7;

public class CreditCardPayment extends Payment {
    @Override
    public void pay() {
        System.out.println("Bill was paid by credit card");
    }

    @Override
    public void showPaymentInfo() {
        System.out.println("Payment was completed by using credit card ! ");
    }
}
