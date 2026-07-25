package utility;

public class Validation {

    public static boolean validateMenueChoice(int choice) {
        if( choice >= 0 && choice <= 10)return true;
        return false;
    }

    public static boolean validateRepeatMenu(char again){
        if(Character.toLowerCase(again) == 'y' || Character.toLowerCase(again) == 'n' )return true;
        else return false;
    }
}
