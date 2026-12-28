public class User {
    private final String userName;
    private final String phoneNo;

    public String getPhoneNo() {
        return phoneNo;
    }
    public String getUserName() {
        return userName;
    }

    User(String userName , String phoneNo){
        this.userName = userName;
        this.phoneNo = phoneNo;
    }
   
}
