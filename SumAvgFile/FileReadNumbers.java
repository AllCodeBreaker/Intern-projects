
import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;

public class FileReadNumbers {

    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the file name: ");
    String fileName = scanner.nextLine();

    ArrayList<Integer> numberList = new ArrayList<>();


try{
        File file = new File(fileName);
        Scanner fileReader = new Scanner(file);

        while(fileReader.hasNextInt()){
            numberList.add(fileReader.nextInt());
        }
         int sum = 0;
    for(int i : numberList){
        sum = sum + i;
    }
    double avg = (double) sum/numberList.size();


    System.out.println("Sum :" + sum + "\nAverage :"+avg);
    fileReader.close();
    
    }catch(IOException e1){
        System.out.println("File not found!!");
    }catch(NumberFormatException e2){
        System.out.println("Data format Error!");
    }
    scanner.close();
    
    }

   
}
