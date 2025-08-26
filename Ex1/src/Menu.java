import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManager productManager = new ProductManager();
        while(true){
            System.out.println("++Product Manager System++");
            System.out.println("|1. Add new product       |");
            System.out.println("|2. Show list product     |");
            System.out.println("|3. Delete employee by id |");
            System.out.println("|4. Find employee by name |");
            System.out.println("|0.Exits                  |");
            System.out.println("++----------------------++");
            int choice = scanner.nextInt();
            controlMenu(productManager, choice);
        }
    }
    public static void controlMenu(ProductManager manager, int choice){
        Scanner scanner = new Scanner(System.in);
        if(choice == 0){
            System.out.println("Exiting........");
            System.exit(0);
        }
        switch(choice){
            case 1:
                manager.addProduct();
                break;
            case 2:
                manager.showAllProducts();
                break;
            case 3:
                scanner.nextLine();
                System.out.println("Enter product code:");
                String deleteCode = scanner.nextLine();
                manager.deleteProduct(deleteCode);
                break;
            case 4:
                scanner.nextLine();
                System.out.println("Enter product code:");
                String findCode = scanner.nextLine();
                manager.findProducts(findCode);
                break;
        }
    }
}
