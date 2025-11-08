package structurel.facade;

public class VegRestaurant implements Hotel<VegMenu> {
    @Override
    public VegMenu getMenus() {
        VegMenu vegMenu = new VegMenu();
        vegMenu.setDosa("Masala Dosa");
        return vegMenu;
    }
}
