public class Bank {
    private Account[] accounts;
    private int pointer;
    private Account currentAccount;

    public Bank() {
        this.accounts = new Account[10];
        this.pointer = 0;
        this.currentAccount=null;
    }
    public  void createAccount(String fullName,String username,String password,int balance){
        Account account=new Account(fullName, username, password, balance);
        accounts[pointer]=account;
        pointer++;
    }
    public void login(String username,String password){
        for (Account account : accounts) {
            if (account != null
                    && account.getUsername().equals(username)
                    && account.getPassword().equals(password)
            ) {
                currentAccount = account;
                System.out.println("User login successfully");
                return;
            }
        }
        System.out.println("Invalid username and password... ");

    }
    public void logout(){
        currentAccount=null;
    }
    public  void showCurrentUser(){
        if(currentAccount==null){
            System.out.println("No user is logged in...");
            return;
        }
        System.out.println(currentAccount.getFullName());
    }
    public void deposit(int amount){
        if(currentAccount==null){
            System.out.println("No user logged in...");
            return;
        }
        currentAccount.deposit(amount);
        System.out.println(amount +" is deposited.....");
    }
    public  void withdraw(int amount){
        if(currentAccount==null){
            System.out.println("No user logged in...");
            return;
        }
        currentAccount.withdraw(amount);
        System.out.println(amount +" is withdraw.....");


    }
    public void  showCurrentBalance(){
        if(currentAccount==null){
            System.out.println("No user logged in...");
            return;
        }
        currentAccount.showCurrentBalance();
    }
    public  void showLastRecord(){
        if(currentAccount==null){
            System.out.println("No user logged in...");
            return;
        }
        currentAccount.showLastRecord();
    }
}

