
import java.util.Scanner;

public class StudentScoreAnalyzer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student mark: ");
        int mark = scanner.nextInt();

        if (mark > 100) {
            System.out.println("Mark should be less than or equal to 100");
        }else if( mark >= 90){
            System.out.println("You got A grade - Excellent");
        }else if(mark >= 80){
            System.out.println("You got B grade - Good job");
        }else if(mark >= 70){
            System.out.println("You got C garde - Fair Performance");
        }else if(mark >= 60){
            System.out.println("You got D garde - Needs Improvement");
        }else if(mark < 60 && mark > 0){
            System.out.println("You got F garde - Restart!");
        }else{
            System.out.println("Marks cant be neative");
        }

        scanner.close();
    }
}
