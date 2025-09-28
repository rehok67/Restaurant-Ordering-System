package PaymentTypes;

public class CreditCard extends PaymentType {
    private final String number;
    private final String holderName;
    @SuppressWarnings("unused")
    private final String expiry;
    @SuppressWarnings("unused")
    private final String cvv;

    private CreditCard(double amount, String number, String holderName, String expiry, String cvv) {
        super(amount);
        this.number = number;
        this.holderName = holderName;
        this.expiry = expiry;
        this.cvv = cvv;
    }

    public static CreditCard create(double amount, String number, String holderName, String expiry, String cvv) {
        return new CreditCard(amount, number, holderName, expiry, cvv);
    }

    @Override
    public String describe() {
        String last4 = number.substring(Math.max(0, number.length() - 4));
        return "CreditCard ****" + last4 + " (" + holderName + "), amount=" + getAmount();
    }
}
