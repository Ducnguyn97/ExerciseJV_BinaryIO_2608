import java.io.Serializable;

public class Product implements Serializable {
    private String productCode;
    private String productName;
    private double productPrice;
    private String productBranch;
    private String productDescription;

    public Product(){};

    public Product(String productCode, String productName, double productPrice, String productBranch, String productDescription) {
        this.productCode = productCode;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productBranch = productBranch;
        this.productDescription = productDescription;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductBranch() {
        return productBranch;
    }

    public void setProductBranch(String productBranch) {
        this.productBranch = productBranch;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productCode=" + productCode  +
                ", productName=" + productName  +
                ", productPrice=" + productPrice +
                ", productBranch=" + productBranch +
                ", productDescription=" + productDescription+
                '}';
    }
}
