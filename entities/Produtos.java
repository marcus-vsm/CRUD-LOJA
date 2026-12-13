package entities;

public class Produtos {

    private int id;
    private String brand;
    private String model;
    private int price;

    public Produtos(int price, String brand, String model, int id) {
        this.price = price;
        this.brand = brand;
        this.model = model;
        this.id = id;
    }
    public Produtos(int price, String brand, String model) {
        this.price = price;
        this.brand = brand;
        this.model = model;
    }

    public Produtos(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
