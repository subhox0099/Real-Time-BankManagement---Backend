package org.example;

import java.util.Scanner;

public class bankapp {
    public static void main(String[] args) {

        AccountService accountService = new AccountService();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n=== Welcome to our Bank ===");
            System.out.println("1. Create Account");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. My Transactions");
            System.out.println("5. Admin Panel");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accountNumber = sc.nextInt();

                    System.out.print("Enter your name: ");
                    String name = sc.next();

                    System.out.print("Enter your pin: ");
                    int pin = sc.nextInt();

                    System.out.print("Enter initial deposit (>1000): ");
                    double amount = sc.nextDouble();

                    accountService.createaccount(accountNumber, name, pin, amount);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int userid = sc.nextInt();

                    System.out.print("Enter amount to withdraw: ");
                    amount = sc.nextDouble();

                    System.out.print("Enter your pin: ");
                    pin = sc.nextInt();

                    accountService.withdraw(userid, amount, pin);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    userid = sc.nextInt();

                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();

                    accountService.deposit(userid, deposit);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    userid = sc.nextInt();

                    accountService.seetransaction(userid);
                    break;

                case 5:
                    System.out.println("welcome to admin panel");

                    System.out.println("enter your id");
                    int id = sc.nextInt();
                    System.out.println("enter your pin");
                     String pass = sc.next();


                     AdminPanel admin = new AdminPanel(accountService.getrepository());

                     if(admin.verifyadmin(id, pass)){
                         System.out.println("1. view account ");
                         System.out.println("freeze account");
                         System.out.println("unfreeze account");


                         int adminchoice = sc.nextInt();
                         switch (adminchoice) {

                             case 1:
                                    admin.getaccounts();
                                    break;

                                    case 2:
                                        System.out.println("enter user id:");
                                        int aid = sc.nextInt();
                                        admin.freezeacc(aid);
                                        break;


                                        case 3:
                                            System.out.println("enter user id:");
                                            int bid = sc.nextInt();
                                            admin.unfreezeid(bid);
                                            break;

                             default:
                                 System.out.println("invalid choice");

                         }

                     }
                     else{
                         System.out.println("invalid admin credentials");
                     }
                case 6:
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Please enter a valid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}
