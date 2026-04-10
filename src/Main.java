import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Lets playing number guessing game (1-100)");
        System.out.println("To exit game enter -1");
        int randNum = (int)(Math.random()*100)+1;
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("Guess the number");

            int num = scanner.nextInt();
            if(randNum==num){
                System.out.println("Correct!");
                break;
            }else if(randNum>num){
                System.out.println("The number is greater than that");
            }else if(num == -1){
                System.out.println("Okay bye!");
                break;
            } if(randNum<num){
                System.out.println("The number is smaller than that");
            }
        }

    }
}

