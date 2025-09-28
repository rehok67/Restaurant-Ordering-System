package PaymentTypes;

public class PayPal extends PaymentType {
    private String email;
    @SuppressWarnings("unused")
    private String password;

    private PayPal(double amount, String email, String password) {
        super(amount);
        this.email = email;
        this.password = password;
    }

    public static PayPal create(double amount, String email, String password) {
        return new PayPal(amount, email, password);
    }

    @Override
    public String describe() {
        return "PayPal account with email: " + email + ", amount=" + getAmount();
    }
    
}
