package structurel.facade;

public class NonVegRestaurant implements Hotel<NonVegMenu> {
    @Override
    public NonVegMenu getMenus() {
        NonVegMenu nonVegMenu = new NonVegMenu();
        nonVegMenu.setPizza("Chicken Pizza");
        nonVegMenu.setFruitJuice("Mango Juice");
        return nonVegMenu;
    }
}
