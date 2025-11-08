package structurel.facade;

public class NonVegMenu {
    private String pizza;
    private String fruitJuice;

    public String getPizza() { return pizza; }
    public void setPizza(String pizza) { this.pizza = pizza; }

    public String getFruitJuice() { return fruitJuice; }
    public void setFruitJuice(String fruitJuice) { this.fruitJuice = fruitJuice; }

    @Override
    public String toString() {
        return "NonVegMenu{pizza='" + pizza + "', fruitJuice='" + fruitJuice + "'}";
    }
}
