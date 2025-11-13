package is2025.ut4.productapi.domain;

public class Product {
    private String code;
    private String description;
    private double price;
    private int stock;
    

    public Product(String code, String description, double price, int stock, double tax) {
        this.code = code;
        this.description = description;
        
        this.stock = stock;
       
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    
}
