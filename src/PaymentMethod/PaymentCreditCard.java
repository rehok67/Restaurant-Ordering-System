package PaymentMethod;

import PaymentTypes.CreditCard;


public class PaymentCreditCard implements PaymentMethod {
    CreditCard creditCard;
    public PaymentCreditCard(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

    @Override
    public void pay(double price) {
        if (isValidAmount(price)) {
            creditCard.setAmount(creditCard.getAmount() - price);
            System.out.println("Paid " + price + " using Credit Card.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public boolean isValidAmount(double amount) {

        if (creditCard.getAmount() >= amount) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public boolean isValid() {
    return creditCard != null && creditCard.getAmount() > 0;
}
    
}
