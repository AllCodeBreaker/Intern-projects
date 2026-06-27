import java.util.Scanner;
public class MemoryPool                     
{
    String[] work;
    boolean[] stt;
    int size;
    public MemoryPool(int size) 
    {
        this.size=size;
        work = new String[size];
stt = new boolean[size];
        for (int i=0;i < size;i++) 
            {
            work[i]="Object-" + i;
            stt[i]=false;
        }
    }
    public void reqObj()
    {
        for (int i=0;i<size;i++) 
            {
            if (!stt[i]) 
                {
                stt[i] = true;
                System.out.println("Allocated: "+work[i]);
                return;
         }
        }
        System.out.println("Memory Pool Full!");
    }
    public void relObj(int id) 
    {
        if (id>=0&&id<size) 
            {
            if (stt[id])
                {
             stt[id]=false;
             System.out.println("Released: "+work[id]);
            } 
            else {
                System.out.println("Object already free");
         }
        } else {
            System.out.println("Invalid Object ID");
        }
    }
    public void disPool() 
    {
        System.out.println("\nMemory Pool Status");
        for (int i=0;i<size;i++)
             {
            System.out.println(
                    work[i]+"=" +
                    (stt[i]?"IN USE":"FREE"));
        }
    }
    public static void main(String[] args) 
    {
        Scanner firstScan=new Scanner(System.in);
        System.out.print("Enter Pool Size: ");
        int size=firstScan.nextInt();
        MemoryPool mp=new MemoryPool(size);
        while (true) 
            {
            System.out.println("Select Option: ");
            System.out.println("1. Request Object");
            System.out.println("2. Release Object");
            System.out.println("3. Display Pool");
            System.out.println("4. Exit");
            int choice=firstScan.nextInt();
            switch (choice) {
                case 1:
                 mp.reqObj();
                    break;
                case 2:
                    System.out.print("Enter Object ID to Release: ");
                  int id=firstScan.nextInt();
                    mp.relObj(id);
                    break;
                case 3:
                  mp.disPool();
                    break;
                case 4:
                  System.out.println("Exiting--");
                    firstScan.close();
                  return;
                default:
                  System.out.println("Invalid Choice");
            }
    }
}
}