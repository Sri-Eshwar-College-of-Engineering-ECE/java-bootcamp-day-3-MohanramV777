import java.util.Scanner;
public class BankAccount{
    Scanner scanner = new Scanner(System.in);
    int AccountNum= scanner.nextInt();
    int balance= scanner.nextInt();
    static String bankName="State Bank";
    public static void main(String[] args) {
        for(int i=0;i<2;i++){
        System.out.println("Enter the Account Number And the Balance :");
        BankAccount account1 = new BankAccount();
        System.out.println("Account Number: "+ account1.AccountNum);
        System.out.println("Balance : "+account1.balance);
        System.out.println("Bank Name : "+bankName);
    }
}
}