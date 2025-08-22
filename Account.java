public class Account {
    private String fullName;
    private String username;
    private String password;
    private int balance;
    private int lastRecord;

    public Account(String fullName, String username, String password, int balance) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.balance = balance;
        this.lastRecord = 0;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public void deposit(int ammount) {
        balance += ammount;
        lastRecord = ammount;
    }

    public void withdraw(int ammount) {
        if (ammount < balance) {
            balance -= ammount;
            lastRecord = -ammount;
        } else {
            System.out.println("Insufficient balance....");
        }
    }

    public void showCurrentBalance() {
        System.out.println("Your current balance is " + balance);
    }

    public void showLastRecord() {
        System.out.println((lastRecord > 0 ? "+" : "") + lastRecord);

    }
}
