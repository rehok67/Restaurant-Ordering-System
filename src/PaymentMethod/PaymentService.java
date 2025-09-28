package PaymentMethod;

public class PaymentService {
    private PaymentMethod paymentMethod;

    public PaymentService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processOrder(double price) {
        if (paymentMethod.isValidAmount(price)) {
            paymentMethod.pay(price);
        } else {
            System.out.println("Payment failed: Invalid amount or insufficient funds.");
        }
    }
    
}
