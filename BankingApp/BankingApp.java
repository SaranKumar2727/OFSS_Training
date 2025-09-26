package BankingApp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class BankingApp {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome");
        System.out.print("Username: ");
        String uname = sc.nextLine();
        System.out.print("Password: ");
        String pwd = sc.nextLine();
        try  {
        	String url="jdbc:mysql://localhost:3306/bankingapp";
			String username="root";
			String password="1234";
			Connection conn=DriverManager.getConnection(url,username,password);
			System.out.println("Connected");
        	
            User user = Authenticator.login(uname, pwd,conn);
            if (user != null) {
                showMenu(user, conn);
            } else {
                System.out.println("Authentication failed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void showMenu(User user, Connection conn) {
        Transaction txn = new Transaction(user, conn);
        boolean continueBanking = true;

        while (continueBanking) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdrawal");
            System.out.println("3. Check Balance");
            System.out.println("4. Edit Profile");
            System.out.println("5. Change Password");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit:  ");
                    long depAmt = Long.parseLong(sc.nextLine());
                    txn.deposit(depAmt);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw:  ");
                    long wdAmt = Long.parseLong(sc.nextLine());
                    txn.withdraw(wdAmt);
                    break;
                case 3:
                    System.out.println("Current balance: " + user.balance);
                    break;
                case 4:
                    Miscellaneous.editProfile(user, conn);
                    break;
                case 5:
                    Miscellaneous.changePassword(user, conn);
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }

            System.out.print("\nDo you want to continue? (yes/no): ");
            String response = sc.nextLine().trim().toLowerCase();
            continueBanking = response.equals("yes");
        }

        System.out.println("Thank you!");
    }
}

