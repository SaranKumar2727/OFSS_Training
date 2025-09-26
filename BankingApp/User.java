package BankingApp;

public class User {
    int id;
    String username;
    String password;
    String email;
    String phone;
    long balance;

    public User(int id, String username, String password, String email, String phone, long balance) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.balance = balance;
    }
}
