package com.rajeev.banking;

import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        BankService service = new BankService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Account No: ");
                        int saNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String saName = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double saBal = sc.nextDouble();
                        service.createSavingsAccount(saNo, saName, saBal);
                        break;

                    case 2:
                        System.out.print("Account No: ");
                        int caNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String caName = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double caBal = sc.nextDouble();
                        service.createCurrentAccount(caNo, caName, caBal);
                        break;

                    case 3:
                        System.out.print("Account No: ");
                        int dNo = sc.nextInt();
                        BankAccount dAcc = service.getAccount(dNo);
                        System.out.print("Amount: ");
                        double dAmt = sc.nextDouble();
                        dAcc.deposit(dAmt);
                        break;

                    case 4:
                        System.out.print("Account No: ");
                        int wNo = sc.nextInt();
                        BankAccount wAcc = service.getAccount(wNo);
                        System.out.print("Amount: ");
                        double wAmt = sc.nextDouble();
                        wAcc.withdraw(wAmt);
                        break;

                    case 5:
                        service.displayAllAccounts();
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
