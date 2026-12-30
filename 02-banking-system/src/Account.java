public class Account {
    private final String accountNum;
    private String passKey;
    private long balance = 0 ;
    private int wrongAttempts = 0;
    private final User user ;

    Account(String accountNum , String passKey ,User user){
        this.accountNum = accountNum;
        this.passKey = passKey;
        this.user = user;
    }
    public String getAccountNum(){
        return accountNum;
    }
    public long getBalance(){
        return balance;
    }
    public boolean isLocked(){
        if(wrongAttempts<3){
            return false;
        }
        return true;
    }
    public boolean verifyPin(String pin){
        if(isLocked()){
            return false;
        }
        if(pin.equals(passKey)){
            wrongAttempts = 0;
            return true;
        }
        wrongAttempts++;
        return false;
    }
    public boolean deposit(long amount){
        if(amount>0){
            balance += amount;
            return true;
        }
        return false;
    }
    public boolean withDraw(long amount){
        if(amount>balance && amount<=0){
            return false;
        }
        balance -= amount;
        return true;
    }
    public boolean changePin(String currPin ,String newPin){
        if(currPin.equals(passKey)){
            if(currPin.equals(newPin)){
                return false;
            }
            else if(newPin.length()==4){
                passKey = newPin;
                return true;
            }
    }
    return false;
    }
}

