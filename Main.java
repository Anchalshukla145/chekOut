package Sir.SystemDesign;

interface PaymentProvider {
    boolean charge(double amount);
}

interface Refund {
    void refund(double amount);
}

class StripePayment implements PaymentProvider, Refund {

    @Override
    public boolean charge(double amount) {
        System.out.println("Stripe charged ₹" + amount);
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println("Stripe refunded ₹" + amount);
    }
}

class PaypalPayment implements PaymentProvider {

    @Override
    public boolean charge(double amount) {
        System.out.println("Paypal charged ₹" + amount);
        return true;
    }
}

class StoreCreditPayment implements PaymentProvider {

    @Override
    public boolean charge(double amount) {
        System.out.println("Store Credit deducted ₹" + amount);
        return true;
    }
}

class FraudChecker {

    public boolean check() {
        return true;
    }
}

class RetryService {

    public boolean retry(PaymentProvider provider, double amount) {
        return provider.charge(amount);
    }
}

class Checkout {

    FraudChecker fraud = new FraudChecker();
    RetryService retry = new RetryService();

    public void payment(PaymentProvider firstProvider,
                        double firstAmount,
                        PaymentProvider secondProvider,
                        double secondAmount) {

        if (!fraud.check()) {
            System.out.println("Fraud Found");
            return;
        }

        boolean first = retry.retry(firstProvider, firstAmount);

        if (!first) {
            System.out.println("First Payment Failed");
            return;
        }

        boolean second = retry.retry(secondProvider, secondAmount);

        if (!second) {

            System.out.println("Second Payment Failed");

            if (firstProvider instanceof Refund) {
                ((Refund) firstProvider).refund(firstAmount);
            }

            return;
        }

        System.out.println("Payment Successful");
    }
}

public class Main {

    public static void main(String[] args) {

        PaymentProvider wallet = new StoreCreditPayment();
        PaymentProvider stripe = new StripePayment();

        Checkout checkout = new Checkout();

        checkout.payment(wallet, 30, stripe, 70);
    }
}