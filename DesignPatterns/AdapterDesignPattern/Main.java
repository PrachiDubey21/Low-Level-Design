package DesignPatterns.AdapterDesignPattern;

//interface
interface PaymentProcessor {
    void pay(double amount);
}

// adaptee
class PayPal {

    public void makePayment(double amount) {
        System.out.println("Payment made using PayPal: Rs." + amount);
    }
}

// adapter
class PayPalAdapter implements PaymentProcessor {

    private PayPal payPal;

    public PayPalAdapter(PayPal payPal) {
        this.payPal = payPal;
    }

    @Override
    public void pay(double amount) {
        payPal.makePayment(amount);
    }
}

//client
class ShoppingCart {

    public void checkout(PaymentProcessor processor, double amount) {
        processor.pay(amount);
    }
}


public class Main {

    public static void main(String[] args) {

        PayPal payPal = new PayPal();
        PaymentProcessor adapter = new PayPalAdapter(payPal);
        ShoppingCart cart = new ShoppingCart();

        cart.checkout(adapter, 1500);

    }
}