package structurel.facade;

public class HotelKeeperImplementation implements HotelKeeper {

    @Override
    public VegMenu getVegMenu() {
        VegRestaurant vegRestaurant = new VegRestaurant();
        return vegRestaurant.getMenus();
    }

    @Override
    public NonVegMenu getNonVegMenu() {
        NonVegRestaurant nonVegRestaurant = new NonVegRestaurant();
        return nonVegRestaurant.getMenus();
    }
}
