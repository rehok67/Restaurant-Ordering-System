package PaymentTypes;

public abstract class  PaymentType {
    private double amount;

    protected PaymentType(double amount) {
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public abstract String describe();
}
