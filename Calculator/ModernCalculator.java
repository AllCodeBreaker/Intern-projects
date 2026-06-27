
import java.util.Scanner;

public class ModernCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        DataTypeHandler dth = new DataTypeHandler();

        String data1, data2;
        int operation;

        do {

            System.out.println("1.Addition\n2.Subtraction\n3.Multliplication\n4.Division\n5.Exit\n");
            System.out.print("Enter choice: ");
            String strOperation = scanner.nextLine();
            operation = (dth.findDataTypeOfString(strOperation).equals("int")) ? Integer.parseInt(strOperation) : -1;

            if (operation > 0 && operation <= 4) {
                System.out.println("Enter value 1:");
                data1 = scanner.nextLine();

                System.out.println("Enter value 2:");
                data2 = scanner.nextLine();
                if (dth.checkAnyOneString(data1, data2)) {
                    //Any one or both strings
                    System.out.println("Strings Cant be Added!\nPlease enter valid data...");
                    operation = -1; //reset
                }

            }

            switch (operation) {
                case 1:
                    if (dth.checkAnyOneDouble(data1, data2)) {

                        //Any one or both Double
                        double d1 = Double.parseDouble(data1);
                        double d2 = Double.parseDouble(data2);

                        System.out.println("Sum of " + data1 + " and " + data2 + " is " + (d1 + d2));
                    } else {
                        //Any Both are ints
                        int d1 = Integer.parseInt(data1);
                        int d2 = Integer.parseInt(data2);

                        System.out.println("Sum of " + data1 + " and " + data2 + " is " + (d1 + d2));
                    }

                    break;

                case 2:

                    if (dth.checkAnyOneDouble(data1, data2)) {

                        //Any one or both Double
                        double d1 = Double.parseDouble(data1);
                        double d2 = Double.parseDouble(data2);

                        System.out.println("Subtraction of " + data1 + " and " + data2 + " is " + (d1 - d2));
                    } else {
                        //Any Both are ints                    
                        int d1 = Integer.parseInt(data1);
                        int d2 = Integer.parseInt(data2);

                        System.out.println("Subtraction of " + data1 + " and " + data2 + " is " + (d1 - d2));
                    }
                    break;
                case 3:

                    if (dth.checkAnyOneDouble(data1, data2)) {

                        //Any one or both Double
                        double d1 = Double.parseDouble(data1);
                        double d2 = Double.parseDouble(data2);

                        System.out.println("Multliplication of " + data1 + " and " + data2 + " is " + (d1 * d2));
                    } else {
                        //Any Both are ints                    
                        int d1 = Integer.parseInt(data1);
                        int d2 = Integer.parseInt(data2);

                        System.out.println("Multliplication of " + data1 + " and " + data2 + " is " + (d1 * d2));
                    }
                    break;

                case 4:

                    if (dth.checkAnyOneDouble(data1, data2)) {

                        //Any one or both Double
                        double d1 = Double.parseDouble(data1);
                        double d2 = Double.parseDouble(data2);

                        System.out.println("Division of " + data1 + " and " + data2 + " is " + (d1 / d2));
                    } else {
                        //Any Both are ints                    
                        int d1 = Integer.parseInt(data1);
                        int d2 = Integer.parseInt(data2);

                        System.out.println("Division of " + data1 + " and " + data2 + " is " + (d1 / d2));
                    }

                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    break;
            }
        } while (operation != 5);

        scanner.close();
    }
}
