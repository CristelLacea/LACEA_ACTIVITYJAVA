public class permissionManager {
    
    public void getPermission(user user){
        System.out.println("Permission for"+ user.getUsername() + "(" + user.getRole + "):");

        switch (user.getRole().toLowerCase()) {
            case "student":

            System.out.println("-VIEW ONLY");
                
                break;

            case "teacher":

            System.out.println("-VIEW");
            System.out.println("-EDIT");

            break;

            case "admin":

            System.out.println("-VIEW");
            System.out.println("-EDIT");
            System.out.println("-DELETE/FULL ACCESS");

            break;
        
            default:

            System.out.println("Unknown role.");
                break;
        }
    }
}
