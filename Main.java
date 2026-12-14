import java.util.Scanner;

public class Main {
    public static void main(String[] aregs) {
        boolean infiniteLoop = true;
        double[] accountBalance = new double[1000];

        String[] accountName = new String[1000];
        int option, size = 100;

        while (infiniteLoop) {
            System.out.println("Welcome to the Banking App ");
            System.out.println("Banking Menu :");
            System.out.println(" Select Any One Option From Below :");
            System.out.println("1. Add Customer Account ");
            System.out.println("2. Change Customer Name ");
            System.out.println("3. Check Customer Account Balance ");
            System.out.println("4. Update Customer Account Balance ");
            System.out.println("5. Summary of All Customer Account Balance ");
            System.out.println("6. Exit ");
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Your Option To Proceed Ahead : ");
            option = sc.nextInt();

            if (option == 1) {
                System.out.println("\n Add Customer Account \n Menu -->>");
                sc.nextLine();
                System.out.print("\nEnter Customer Name : ");
                String name = sc.nextLine();
                accountName[size] = name;

                System.out.println("\nEnter Opening Balance : ");
                double amt = sc.nextDouble();
                accountBalance[size] = amt;

                System.out.println("\nCustomer Account Added Successfully !\n");

                System.out.println("Account Details : \n");
                System.out.println("Account Number : " + (size));
                System.out.println("Account Name : " + accountName[size]);
                System.out.println("Account Balance : " + accountBalance[size] + "Rs \n");
                System.out.println("-----------------------------------------------------");
                size = size + 1;
            } else if (option == 2) {
                System.out.println("\n Change Customer Name \n Menu -->>");
                System.out.print("\nEnter Customer Account Number : ");

                int accountIndex;
                String temp;

                accountIndex = sc.nextInt();
                sc.nextLine();

                if (accountIndex > size) {
                    System.out.println("\n Invalid Account Number !\n");
                    System.out.println("Terminating the Program !..... \n");
                } else {
                    temp = accountName[accountIndex];
                    System.out.print("\nEnter New Customer Name : ");
                    String newName = sc.nextLine();
                    accountName[accountIndex] = newName;
                    System.out.println("\nCustomer Name Updated Successfully From " + temp + " To " + newName + "! \n");
                }
            }
        }
    }
}