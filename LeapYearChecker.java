import java.util.Scanner;
public class LeapYearChecker{
    public static Scanner scanner = new Scanner(System.in);
    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }
    public static boolean isLeapYear(int year){
        if (year % 4 == 0){
            if (year % 100 == 0){
                if (year % 400 == 0){
                    return true;

                }else{
                    return false;
                }
            }else{
                return true;
            }
        }
    return false;
    
        


    }

    public static void main(String[] args) {
        int input = getIntInput("Enter a year: ");
        if (isLeapYear(input)){
            System.out.println(input + " is a leap year");
        }else{
            System.out.println(input + " is not a leap year");
        };
        
        
    }














}