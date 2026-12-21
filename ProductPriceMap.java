
import java.util.*;

public class ProductPriceMap {
    public static void main(String[] args) {

        Map<String, Double> products = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PRODUCT PRICE MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Price");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    products.put(name, price);
                    System.out.println("Product Added Successfully!");
                    break;

                case 2:
                    System.out.println("Product List:");
                    for (String key : products.keySet()) {
                        System.out.println(key + " : Rs." + products.get(key));
                    }
                    break;

                case 3:
                    System.out.print("Enter Product Name: ");
                    name = sc.next();

                    if (products.containsKey(name)) {
                        System.out.println("Price: Rs." + products.get(name));
                    } else {
                        System.out.println("Product Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product Name: ");
                    name = sc.next();

                    if (products.containsKey(name)) {
                        System.out.print("Enter New Price: ");
                        price = sc.nextDouble();

                        products.put(name, price);
                        System.out.println("Price Updated Successfully!");
                    } else {
                        System.out.println("Product Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Product Name: ");
                    name = sc.next();

                    if (products.remove(name) != null) {
                        System.out.println("Product Deleted Successfully!");
                    } else {
                        System.out.println("Product Not Found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
