package FoodServiceFactory;

import FoodPlaces.CoffeeShop;
import FoodPlaces.Restaurant;

public abstract class FoodService {
    public abstract Restaurant createRestaurant();
    public abstract CoffeeShop createCoffeeShop();
}