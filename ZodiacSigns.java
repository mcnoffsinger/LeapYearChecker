import java.util.Scanner;

public class ZodiacSigns{

    public static Scanner scanner = new Scanner(System.in);
    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }
    public static String yearOfWhat(int yearMod12){
        switch(yearMod12){
            case 0:
                return "Monkey";
            case 1:
                return "Rooster";
            case 2:
                return "Dog";
            case 3:
                return "Pig";
            case 4:
                return "Rat";
            case 5:
                return "Ox";
            case 6:
                return "Tiger";
            case 7:
                return "Rabbit";
            case 8:
                return "Dragon";
            case 9:
                return "Snake";
            case 10:
                return "Horse";
            case 11:
                return "Sheep";
            default:
                return "Evan should stop speaking";

                

        }
    }
    public static void main(String[] args) {
        int input = getIntInput("Enter a year: ");
        System.out.println("The Chinese Zodiac animal for " + input + " is the " + yearOfWhat(input%12));

    }
    




}