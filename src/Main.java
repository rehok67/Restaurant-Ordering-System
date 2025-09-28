import FoodServiceFactory.*;
import FoodPlaces.*;
import PaymentMethod.*;
import PaymentTypes.*;

public class Main {
    public static void main(String[] args) {
        // Abstract Factory Pattern Example
        
        // American Food Service Factory
        FoodService americanService = new AmericanFoodService();
        Restaurant americanRestaurant = americanService.createRestaurant();
        CoffeeShop americanCoffeeShop = americanService.createCoffeeShop();
        
        System.out.println("=== American Food Service ===");
        System.out.println(americanRestaurant.serve());
        System.out.println(americanCoffeeShop.serve());
        
        // Italian Food Service Factory
        FoodService italianService = new ItalianFoodService();
        Restaurant italianRestaurant = italianService.createRestaurant();
        CoffeeShop italianCoffeeShop = italianService.createCoffeeShop();
        
        System.out.println("\n=== Italian Food Service ===");
        System.out.println(italianRestaurant.serve());
        System.out.println(italianCoffeeShop.serve());
        
        // Strategy Pattern Example
        System.out.println("\n=== Strategy Pattern - Payment Methods ===");
        
        // Create payment types
        CreditCard creditCard = CreditCard.create(1000.0, "1234567890123456", "John Doe", "12/25", "123");
        PayPal paypal = PayPal.create(500.0, "john@example.com", "password123");
        Crypto crypto = Crypto.create(2.5, "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa");
        
        // Create payment strategies
        PaymentMethod creditCardStrategy = new PaymentCreditCard(creditCard);
        PaymentMethod paypalStrategy = new PaymentPayPal(paypal);
        PaymentMethod cryptoStrategy = new PaymentCrypto(crypto);
        
        // Test different strategies
        double orderAmount = 150.0;
        
        System.out.println("Order amount: $" + orderAmount);
        System.out.println();
        
        // Using Credit Card
        PaymentService paymentService = new PaymentService(creditCardStrategy);
        System.out.println("Trying Credit Card payment:");
        paymentService.processOrder(orderAmount);
        
        System.out.println();
        
        // Using PayPal
        paymentService = new PaymentService(paypalStrategy);
        System.out.println("Trying PayPal payment:");
        paymentService.processOrder(orderAmount);
        
        System.out.println();
        
        // Using Crypto
        paymentService = new PaymentService(cryptoStrategy);
        System.out.println("Trying Crypto payment:");
        paymentService.processOrder(orderAmount);
        
        // Abstract Factory'nin gücü: Runtime'da factory değiştirme
        System.out.println("\n=== Dynamic Factory Selection ===");
        String cuisine = "italian"; // Bu değer kullanıcıdan gelebilir
        FoodService selectedService = getServiceFactory(cuisine);
        
        Restaurant restaurant = selectedService.createRestaurant();
        CoffeeShop coffeeShop = selectedService.createCoffeeShop();
        
        System.out.println("Selected " + cuisine + " cuisine:");
        System.out.println(restaurant.serve());
        System.out.println(coffeeShop.serve());
    }
    
    // Factory seçimi için yardımcı metod
    private static FoodService getServiceFactory(String cuisineType) {
        switch (cuisineType.toLowerCase()) {
            case "american":
                return new AmericanFoodService();
            case "italian":
                return new ItalianFoodService();
            default:
                throw new IllegalArgumentException("Unknown cuisine type: " + cuisineType);
        }
    }
}
