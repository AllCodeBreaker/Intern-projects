import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static byte chocies() {
        System.out.println("1. Push\n2.Pop\n3.Show\n4.Increment\n5.Exit\n");
        System.out.print("Enter Your Choice: ");
        return scanner.nextByte();
    }

    public static void main(String[] args) throws Exception {
        System.out.print("Enter size of stack: ");
        int size = scanner.nextInt();

        Stack stack = new Stack(size);

        byte ch;
        do {
            ch = chocies();
            
            switch (ch) {
                case 1:
                    System.out.print("Enter Data: ");
                    int data = scanner.nextInt();
                    stack.push(data);
                    stack.display();
                    break;
                case 2:
                    System.out.println(stack.pop() + " Popped from Stack!");
                    stack.display();
                    break;
                case 3:
                    stack.display();
                    break;
                case 4:
                    System.out.print("\nEnter number of values: ");
                    int nums = scanner.nextInt();
                    System.out.print("Enter Value: ");
                    int value = scanner.nextInt();
                    stack.increment(nums, value);
                    stack.display();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice!!!\nTry again...");

            }
        } while (ch != 5);
    }
}
