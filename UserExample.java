//Create a user class and getter setter of the product
class User{
    private String user_name;
    private  String user_password;

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getUser_password() {
        return user_password;
    }

    public void setUser_password(String user_password) {
        this.user_password = user_password;
    }
    
}

public class UserExample {
    public static void main(String[] args) {
        
    User obj=new User();
    obj.setUser_name("priti");
    obj.setUser_password("PRI123");
    System.out.println(obj.getUser_name());
    System.out.println(obj.getUser_password());
    }
}
