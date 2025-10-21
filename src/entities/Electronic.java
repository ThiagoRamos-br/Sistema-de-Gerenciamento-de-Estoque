package entities;

public class Electronic extends Product{
    private String model;
    private String manufacturer;

    public Electronic(String code, String name, Double price, Integer quantityStock, String model, String manufacturer) {
        super(code, name, price, quantityStock );
        this.model = model;
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }


    public void showDetails() {
        System.out.println("====Product Information====");
        System.out.println("Code product: " + getCode());
        System.out.println("Name: " + getName());
        System.out.println("model: " + getModel());
        System.out.println("Quantity in stock: " + getQuantityStock());
    }

}
