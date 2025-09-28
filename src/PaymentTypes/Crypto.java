package PaymentTypes;

public class Crypto extends PaymentType {
    private final String walletAddress;

    private Crypto(double amount, String walletAddress) {
        super(amount);
        this.walletAddress = walletAddress;
    }

    public static Crypto create(double amount, String walletAddress) {
        return new Crypto(amount, walletAddress);
    }

    @Override
    public String describe() {
        return "Crypto wallet at " + walletAddress + ", amount=" + getAmount();
    }
}
