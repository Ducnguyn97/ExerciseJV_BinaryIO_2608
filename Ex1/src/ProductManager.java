import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManager {
private ArrayList<Product> products;
private Scanner scanner;

public ProductManager(){
    products = new ArrayList<>();
    scanner = new Scanner(System.in);
}

public Product getNewProduct() {
    try {
        System.out.println("Enter product code:");
        String productCode = scanner.nextLine();
        System.out.println("Enter product name:");
        String productName = scanner.nextLine();
        System.out.println("Enter product price:");
        double productPrice = scanner.nextDouble();
        System.out.println("Enter product branch:");
        String productBranch = scanner.nextLine();
        System.out.println("Enter product description:");
        String productDescription = scanner.nextLine();
        return new Product(productCode, productName, productPrice, productBranch, productDescription);
    } catch (NumberFormatException e) {
        System.out.println(e.getMessage());
    }catch(Exception e){
        System.out.println(e.getMessage());
    }
  return null;
}
public void addProduct(){
    Product newProduct = getNewProduct();
    if(newProduct != null){
        products.add(newProduct);
        System.out.println("Product added successfully");
    }
    writeDataToFile();
}
public void writeDataToFile(){
    try{
        FileOutputStream fos = new FileOutputStream("D:\\1. Project\\JavaProjects\\ExerciseJV_BinaryIO_2608\\Ex1\\product.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(products);
        oos.close();
        fos.close();
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    } catch (IOException e) {
        e.printStackTrace();
    }
}
public void findProducts(String producCode){
    if(products.isEmpty()){
        System.out.println("No products found");
    }
    for(int i =0; i<products.size(); i++){
        if(products.get(i).getProductCode().equals(producCode)){
            System.out.println(products.get(i).toString());
        }
    }
}
public void showAllProducts(){
    if(products.isEmpty()){
        System.out.println("there are no products found");
    }
    for(Product p : products){
        System.out.println(p.toString());
    }
}
public void deleteProduct(String producCode){
    if(products.isEmpty()){
        System.out.println("No products found");
    }
    for(int i =0; i<products.size(); i++){
        if(products.get(i).getProductCode().equals(producCode)){
            products.remove(i);
            System.out.println("Product deleted successfully");
        }
    }
    writeDataToFile();
}
}
