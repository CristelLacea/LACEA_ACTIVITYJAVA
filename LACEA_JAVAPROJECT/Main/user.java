public class user {
    private String username;
    private String role;

    public user(String username, String role){
        this.username= username;
        this.role= role;

    }
    public String getUsername(){
        return username;
    }

    public String getRole(){
        return role;
    }
}
