package structurel.facade;

public class Main {
    public static void main(String[] args) {
        HotelKeeper hotelKeeper = new HotelKeeperImplementation();

        System.out.println("Veg Menu: " + hotelKeeper.getVegMenu());
        System.out.println("Non-Veg Menu: " + hotelKeeper.getNonVegMenu());
    }
}
