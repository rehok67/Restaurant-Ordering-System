package PaymentMethod;

public interface PaymentMethod {
    public void pay(double price);
    public boolean isValidAmount(double amount); 
    public boolean isValid();
}
