package BankingApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Transaction {
    User user;
    Connection conn;

    public Transaction(User user, Connection conn) {
        this.user = user;
        this.conn = conn;
    }

    public void deposit(long amount) {
        user.balance += amount;
        updateBalance();
        System.out.println("Deposited " + amount + ". New balance: " + user.balance);
    }

    public void withdraw(long amount) {
        if (amount > user.balance) {
            System.out.println("Insufficient balance.");
        } else {
            user.balance -= amount;
            updateBalance();
            System.out.println("Withdrawn " + amount + ". New balance: " + user.balance);
        }
    }

    private void updateBalance() {
        try {
            String query = "UPDATE users SET balance = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setLong(1, user.balance);
            stmt.setInt(2, user.id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
