//F = (C × 9/5) + 32
import java.util.Scanner;
class Main{
    int c;
    Main(int c){
        this.c=c;
    }

    void display()
    {
        float cal=(c*9.0f/5)+32;
        System.out.println(cal);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int c=sc.nextInt();
        Main obj=new Main(c);
        obj.display();

    }
}