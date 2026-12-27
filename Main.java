package cafe_inventory;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLOutput;
import java.util.Scanner;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    // TODO: if the array is full (count is 10), print a message
                    // TODO: else if price <= 0 or quantity < 0, print an error message
                    // TODO: otherwise create the Product with the parameterized
                    //       constructor, store it at products[count] and increase count
                    if(price <=0 || quantity < 0) {
                        throw new IllegalArgumentException("Price and Quantity must be greater than 0");
                    }
                    if(count == 10){
                        System.out.println("Array is full, cannot add more products.");
                    }
                    else {
                        Product product = new Product(name, price, quantity);
                        products[count] = product;
                        count++;
                        System.out.println(name + " is added to the product list.");
                    }
                    break;
                case 2:
                    // TODO: if count is 0 print a message, otherwise loop from 0 to
                    //       count - 1 and call display() on each product
                    //       (print the number i + 1 before each one)
                    if(count == 0){
                        System.out.println("No Products to display.");
                    }
                    else{
                        for(int i=0; i<count; i++){
                            System.out.println((i+1) + ". " + products[i].name + " |  Rs " + products[i].price + " | qty " + products[i].quantity);
                        }
                    }
                    break;
                case 3:
                    // TODO: loop over the stored products, add up stockValue()
                    //       and print the total (message if count is 0)
                    double totalStockValue = 0;
                    if (count == 0) {
                        System.out.println("No products to calculate stock value.");
                    }
                    else {
                        for (int i = 0; i < count; i++) {
                            totalStockValue += products[i].stockValue();
                        }
                        System.out.println("Total stock value: Rs " + totalStockValue);
                    }
                    break;
                case 4:
                    // TODO: calculate the average price as a double and print it
                    //       also print it rounded down using an explicit cast
                    double totalPrice = 0;
                    if (count == 0) {
                        System.out.println("No products to calculate average price.");
                    }
                    else {
                        for(int i=0; i<count; i++){
                            totalPrice += products[i].price;
                        }
                        double avgPrice = totalPrice / count;
                        int roundedAvgPrice = (int) avgPrice;
                        System.out.println("Average price: Rs " + avgPrice);
                        System.out.println("Rounded average price: Rs " + roundedAvgPrice);
                    }
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
                    // TODO: check num is between 1 and count and extra is above 0,
                    //       otherwise print an error; then add extra to the quantity
                    //       of products[num - 1]
                    if(num <= 0 || num > count || extra <=0){
                        System.out.println("Invalid product number or quantity to add.");
                    }
                    else {
                        products[num -1].quantity += extra;
                        System.out.println(products[num -1].name + " quantity updated. New quantity: " + products[num -1].quantity);
                    }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    // TODO: check n is between 1 and count (and the array is not full)
                    // TODO: create a copy of products[n - 1] with the copy constructor,
                    //       add " (copy)" to the copy's name, store it at
                    //       products[count] and increase count
                    if(n <=0 || n > count || count==10) {
                        System.out.println("Invalid product number or array is full.");
                    }
                    else{
                        Product productCopy = new Product(products[n -1]);
                        productCopy.name = products[n -1].name + " (copy)";
                        products[count++] = productCopy;
                        System.out.println(productCopy.name + " is added to the product list.");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }
}
