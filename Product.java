/*Create a class Product with: Instance variables: productId, productName
Static variable: totalProducts
Each time a product object is created, increase totalProducts.
Display:
Product details
Total products created
Expected Concepts: Objects, instance variables, static variables.*/
import java.util.Scanner;
public class Product{
    int productId;
    String productName;
    Product(Scanner scanner) {
        System.out.print("Enter Product ID: ");
        productId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Product Name: ");
        productName = scanner.nextLine();

        
    }
    static int totalProducts=0;

    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Enter the number of products: ");
        int count=scanner.nextInt();
        for(int i=0;i<count;i++){
            Product product=new Product(scanner);  
        System.out.println("Product Id :"+product.productId);
        System.out.println("Product Name : "+product.productName);
        totalProducts++;
        }
        System.out.println("total number of products : "+totalProducts);
    }
}