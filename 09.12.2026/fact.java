import java.util.Scanner;
class Main{
    int n;
    int cal=1;;
    Main(int n)
    {
        this.n=n;
    }

    void display()
    {
        for(int i=n;i>0;i--)
        {
            cal=cal*i;
        }
        System.out.println(cal);
    }
    public static void main(String[] args) {
        {
           Scanner sc=new Scanner(System.in);
           int n=sc.nextInt();
           
           Main obj=new Main(n);
           obj.display();
        }
    }
}