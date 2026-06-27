import java.util.Scanner;
class NumberPattern{
    public static void main(String[] args) 
    {
        int row;
    System.out.print("Enter the number of rows:");
    Scanner sc = new Scanner(System.in);
    row =sc.nextInt();
    for(int i=0;i<row;++i)
    {
        for(int j=0;j<=i;j++)
        {
            System.out.print(i+1);
        }
        System.out.println("");
    }
    sc.close();
    }
}