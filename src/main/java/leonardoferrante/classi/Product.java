package leonardoferrante.classi;

public class Product {
    // attributi
    private long id;
    private String name;
    private String category;
    private Double price;

    // costruttore
    public Product (Long id, String name, String category, Double price) {
        this.id= id;
        this.name = name;
        this.category= category;
        this.price = price;
    }

    // getter setter
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category= category;
    }

    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price= price;
    }


    @Override
    public String toString() {
        return "Product{" +
                "id=" +id +
                "name=" +name +
                "category=" +category+
                "price=" + price +
                "}";
    }

}
