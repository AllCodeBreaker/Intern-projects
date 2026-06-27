import java.util.Scanner;

public class Main {
    
    static Scanner scanner = new Scanner(System.in);

    public static void showChoices(){
        System.out.println("1.Add Task\n2.Show Task\n3.Mark Task Completed\n4.Delete Task\n5.Exit");
    }

    public static void main(String[] args) {
    
        ToDo toDoList = new ToDo();
        int choice;

        do{
            showChoices();
            System.out.print("Enter your choice:");
            choice = scanner.nextInt();
            scanner.nextLine(); //removes empty \n in OS buffer

            switch (choice) {
                case 1:
                    System.out.print("\nEnter the task:");
                    String taskDesc = scanner.nextLine();
                    toDoList.addTask(taskDesc);
                    System.out.println("\nTask Added Successfully!");
                    break;
                
                case 2:
                    toDoList.showTask();
                    break;
            
                case 3:
                    System.out.print("Enter Task ID:");
                    int mark_id = scanner.nextInt();
                    scanner.nextLine(); //removes empty \n in OS buffer
                    toDoList.markAsCompleted(mark_id);
                    System.out.println("\nTask Marked As Done Successfully!");
                    break;

                case 4:
                    System.out.print("\nEnter Task ID:");
                    int remove_id = scanner.nextInt();
                    scanner.nextLine(); //removes empty \n in OS buffer

                    toDoList.removeTask(remove_id);
                    System.out.println("\nTask Removed Successfully!");
                    break;

                case 5:
                    System.out.println("\nExiting....");
                    break;

                default:
                    System.out.println("\nInvalid choice!!\nTry again...");
                    break;
            }
        }while (choice != 5);


    
    
    }
}
