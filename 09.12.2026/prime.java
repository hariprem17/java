import java.util.Scanner;
class Main{
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);

       int n=sc.nextInt();
       int bool=0;

       for(int i=2;i<n;i++)
       {
        if(n%i==0)
        {
            bool=1;
        }
       } 

       if(bool==0)
       {
        System.out.println("prime");
       }
       else{
        System.out.println("not prime");
       }
    }
}