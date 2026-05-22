
import java.util.Random;
import java.util.Scanner;




public class Guessnumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random num = new Random();
        int numberTOguess = num.nextInt(100);
        int guess;
        do { 
            System.out.print("Guess A Number = ");
            guess = sc.nextInt();
            if(numberTOguess == guess){
                System.out.println("Congratulation you are Win ");
                break;
            }else if(guess < numberTOguess){
                System.out.println("this is a hint for you.....you are  guess a low number please choose high number ");
            }else if(guess > numberTOguess){
                System.out.println("you are guess a high number please choosen low number ");
            }
        } while (true);
    }
    
}