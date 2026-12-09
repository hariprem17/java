import java.util.Scanner;
class Main{
    int a,b,c;
    Main(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
    }

    void calculate(){
        float total=a+b+c;
        float per=(total/300)*100;

        System.out.println(per);
    }
    public static void main(String[]args)
    {
       Scanner sc=new Scanner(System.in);
       int a=sc.nextInt();
       int b=sc.nextInt();
       int c=sc.nextInt();
       Main obj=new Main(a,b,c);
       obj.calculate();

    }
}