package structurel.facade;

public interface HotelKeeper {
    VegMenu getVegMenu();
    NonVegMenu getNonVegMenu();
    // If you later add a combined menu, expose it here.
}
