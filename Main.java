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
                System.out.println("======================================================");
            } else if (option == 3) {
                System.out.println("\n Check Customer Account Balance \n Menu -->>");
                System.out.print("\nEnter Customer Account Number : ");
                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size) {
                    System.out.println("\n Invalid Account Number !\n");
                    System.out.println("Terminating the Program !..... \n");
                } else {
                    System.out.println(accountName[accountIndex] + "\nCustomer Account Balance : "
                            + accountBalance[accountIndex] + "Rs \n");
                }
                System.out.println("======================================================");
            } else if (option == 4) {
                System.out.println("\n Update Customer Account Balance \n Menu -->>");
                System.out.println("\n Enter Customer Account Number : ");

                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size) {
                    System.out.println("\n Invalid Account Number !\n");
                    System.out.println("Terminating the Program !..... \n");
                } else {
                    System.out.println("\n Enter the amount to be deposited : ");
                    double amt = sc.nextDouble();

                    accountBalance[accountIndex] += amt;
                    System.out
                            .println("\nCustomer Account Balance Updated Successfully ! \n" + accountName[accountIndex]
                                    + "\n Your Updated Balance is : " + accountBalance[accountIndex] + "Rs \n");
                }
                System.out.println("======================================================");
            } else if (option == 5) {
                System.out.println("\n Summary of All Customer Account Balance \n Menu -->>");
                for (int i = 100; i < size; i++) {
                    System.out.println("Account Number : " + i);
                    System.out.println("Account Name : " + accountName[i]);
                    System.out.println("Account Balance : " + accountBalance[i] + "Rs \n");
                }
                System.out.println("======================================================");
            } else if (option == 6) {
                System.out.println("\n Exiting the banking app !\n");
                System.out.println("Developed By : Diptaman Das \n");
                System.out.println("Thank You For Using The Banking App !\n Built in Bangladesh \n");
                infiniteLoop = false;
            } else {
                System.out.println("\n Invalid Option !\n");
                System.out.println("Terminating the Program !..... \n");
                System.out.println("Developed By : Diptaman Das \n");
                System.out.println("Thank You For Selecting The Banking App !\n Built in Bangladesh \n");
                infiniteLoop = false;
            }
        }
    }
}