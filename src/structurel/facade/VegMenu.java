package structurel.facade;

public class VegMenu {
    private String dosa;

    public String getDosa() { return dosa; }
    public void setDosa(String dosa) { this.dosa = dosa; }

    @Override
    public String toString() {
        return "VegMenu{dosa='" + dosa + "'}";
    }
}
