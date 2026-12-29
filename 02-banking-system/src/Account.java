public class Account {
    private final String accountNum;
    private String passKey;
    private long balance ;
    private int wrongAttempts;
    User user ;

    Account(String accountNum , String passKey , long balance ,int wrongAttempts,User user){
        this.accountNum = accountNum;
        this.balance = balance;
        this.passKey = passKey;
        this.wrongAttempts=wrongAttempts;
        this.user = user;
    }
}
