import java.util.Scanner;
public class Car{
    Scanner scanner = new Scanner(System.in);
    String brand=scanner.nextLine();
    int price=scanner.nextInt();
    static String companyName="ABC Motors";
    public static void main(String[] args){
        for(int i=0;i<=2;i++){
        System.out.println("Enter the car brand and price: ");
        Car car1 = new Car();
        System.out.println("Car Brand: " + car1.brand);
        System.out.println("Car Price: " + car1.price);
        System.out.println("Company Name: " + companyName);
    }
}}