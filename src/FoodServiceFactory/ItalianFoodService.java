package FoodServiceFactory;
import FoodPlaces.*;

public class ItalianFoodService extends FoodService {
    
    @Override
    public Restaurant createRestaurant() {
        return new ItalianRestaurant();
    }

    @Override
    public CoffeeShop createCoffeeShop() {
        return new ItalianCoffeeShop();
    }
}