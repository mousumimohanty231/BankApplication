import java.util.Scanner;

public class Main {
    public static void showMessage() {
        System.out.print("""
                Select your option
                z. Exit
                a.Create account
                b.login
                c.show current user
                d.logout
                e.deposit
                f.Withdraw
                g.current balance
                h.show last record
                Enter your option :""");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        char option = 'z';

        do {
            showMessage();
            option = sc.nextLine().charAt(0);
            switch (option) {
                case 'z' -> System.out.println("Exit..");
                case 'a' -> {
                    System.out.print("Enter your name : ");
                    String fullName = sc.nextLine();
                    System.out.println("Enter your username : ");
                    String username = sc.nextLine();
                    System.out.println("Enter your password :");
                    String password = sc.nextLine();
                    System.out.println("Enter your balance : ");
                    int balance = Integer.parseInt(sc.nextLine());

                    bank.createAccount(fullName, username, password, balance);

                }
                case 'b' -> {
                    System.out.print("Enter your username : ");
                    String username = sc.nextLine();
                    System.out.print("Enter password : ");
                    String password = sc.nextLine();
                    bank.login(username, password);
                }
                case 'c' -> bank.showCurrentUser();
                case 'd' -> bank.logout();
                case 'e' -> {
                    System.out.println("Enter the amount you want to deposit : ");
                    int deposit = Integer.parseInt(sc.nextLine());
                    bank.deposit(deposit);
                }
                case 'f' -> {
                    System.out.println("Enter the amount you want to withdraw : ");
                    int withdraw = Integer.parseInt(sc.nextLine());
                    bank.withdraw(withdraw);
                }
                case 'g' -> bank.showCurrentBalance();
                case 'h' -> bank.showLastRecord();

            }

        } while (option != 'z');
    }
}
