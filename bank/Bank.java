//also called encapsulation
package bank;
// Account class (default access)
class Account {
    public String name;
    protected String email;
    private String password;
    String city; // default access
    // Setter
    public void setPassword(String password) {
        this.password = password;
    }
    // Getter
    public String getPassword() {
        return this.password;
    }
}
public class Bank {
    public static void main(String[] args) {
        Account a1 = new Account();
        a1.name = "shiksha";
        a1.email = "shiksha@example.com";
        a1.setPassword("password123");
        System.out.println("Name: " + a1.name);
        System.out.println("Email: " + a1.email);
        System.out.println("Password: " + a1.getPassword());
    }
}

