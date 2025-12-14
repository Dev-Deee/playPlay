import java.util.Scanner;
public class TwelveDaysOfChristmas{
    public static void main(String[]args){
    
        int day = daysOfChristmas();
        TwelveDaysOfChristmasSongs(day);


    }
    public static int daysOfChristmas(){
        Scanner input = new Scanner(System.in);
        int userInput;

      do{
            System.out.print("Enter a day (1–12): ");
            userInput = input.nextInt();
        }while (userInput < 1 || userInput > 12);

        return userInput;
    }

    public static void TwelveDaysOfChristmasSongs(int day){

        switch (day){
            case 12: 
                        System.out.println("Twelve drummers drumming");
            case 11:
                        System.out.println("Eleven pipers piping");
            case 10: 
                        System.out.println("Ten lords a-leaping");
            case 9: 
                        System.out.println("Nine ladies dancing");
            case 8: 
                        System.out.println("Eight maids a-milking");
            case 7: 
                        System.out.println("Seven swans a-swiming");
            case 6: 
                        System.out.println("Six geese a-laying");
            case 5: 
                        System.out.println("Five gold rings");
            case 4: 
                        System.out.println("Four calling birds");
            case 3: 
                        System.out.println("Three French hens");
            case 2: 
                        System.out.println("Two turtle doves");
            case 1: 
                        System.out.println("A partridge in a pear tree");
                        
                        break;
        }

    }


}
