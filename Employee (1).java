import java.util.Scanner;
public class Employee{
        
        static Scanner scanner = new Scanner(System.in);
        String name=scanner.nextLine();
        static int count=0;
    public static void main(String[] args){
        System.out.println("Enter the number of employees : ");
        int num=scanner.nextInt();
        scanner.nextLine(); 
        for(int i=0;i<num;i++){
        System.out.println("Enter the employee name : ");
        Employee employee1 = new Employee();
        System.out.println("Employee Name: " + employee1.name);
        count++;
        
    }
    System.out.println("Number of Employees: " + count);
}
}