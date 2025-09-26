package BankingApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Miscellaneous {
    static Scanner sc = new Scanner(System.in);

    public static void editProfile(User user, Connection conn) {
        System.out.print("Enter new email: ");
        user.email = sc.nextLine();
        System.out.print("Enter new phone: ");
        user.phone = sc.nextLine();

        try {
            String query = "UPDATE users SET email = ?, phone = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, user.email);
            stmt.setString(2, user.phone);
            stmt.setInt(3, user.id);
            stmt.executeUpdate();
            System.out.println("Profile updated.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void changePassword(User user, Connection conn) {
        System.out.print("Enter current password: ");
        String current = sc.nextLine();
        if (current.equals(user.password)) {
            System.out.print("Enter new password: ");
            user.password = sc.nextLine();

            try {
                String query = "UPDATE users SET password = ? WHERE id = ?";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, user.password);
                stmt.setInt(2, user.id);
                stmt.executeUpdate();
                System.out.println("Password changed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Incorrect current password.");
        }
    }
}
