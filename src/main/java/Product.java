import java.io.Serializable;

public class Product implements Serializable {
    private int id;
    private String productName;
    private String productType;
    private String brand;
    private double cost;
    private int quantity;
    private String imageUrl;

    public Product() {
    }

    public Product(int id, String productName, String productType, String brand, double cost, int quantity, String imageUrl) {
        this.id = id;
        this.productName = productName;
        this.productType = productType;
        this.brand = brand;
        this.cost = cost;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString(){
        return String.format("Product[id:%d, name:%s, type:%s, brand:%s, cost:%.2f, quantity:%d, , image:%s]",id,productName,productType,brand,cost,quantity,imageUrl);
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
