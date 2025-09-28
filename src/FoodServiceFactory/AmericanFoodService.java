package FoodServiceFactory;
import FoodPlaces.*;

public class AmericanFoodService extends FoodService{
    @Override
    public Restaurant createRestaurant() {
        return new AmericanRestaurant();
    }

    @Override
    public CoffeeShop createCoffeeShop() {
        return new AmericanCoffeeShop();
    }
    
}
