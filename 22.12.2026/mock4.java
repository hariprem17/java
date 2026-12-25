import java.util.Scanner;
class Main{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        
    while(true)
    {
        int mark=sc.nextInt();
        if(mark>=75)
        {
            System.out.println("A");
            
        }
        else if(mark>=65 && mark<75)
        {
            System.out.println("B");
            
        }
        else
        {
            System.out.println("poor");
            
        }
    }
    }
}