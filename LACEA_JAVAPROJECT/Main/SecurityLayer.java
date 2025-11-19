
import java.util.Random;

public class SecurityLayer {

    public boolean passwordCheck (String inputPassword){
        String correctPassword = "12345";

        return inputPassword.equals(correctPassword);
    }

    public boolean twoFactorCheck(){
        Random rand = new Random();
        int code = rand.nextInt(900000)+ 100000;

        System.out.println(" Your 2FA code is: "+ code);

        return true;
    }
    
    public boolean intrusionDetection(user user){
        if(!(user.getRole().equals("student") || 
            user.getRole().equals("teacher") ||
             user.getRole().equals("admin"))){

                System.out.println("Intrusion Detected! Invalid role.");

                return false;
             }

             return true;


    }

}
