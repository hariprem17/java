/*Area Calculator
Display a menu:
- 1 → Area of Circle
- 2 → Area of Rectangle
- 3 → Area of Square*/
import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1 → Area of Circle");
        System.out.println("2 → Area of Rectangle");

        int a=sc.nextInt();
        switch(a)
        {
            case 1:
                System.out.println("enter a radius");
                float r=sc.nextInt();
                System.out.println(3.14*r*r);
                break;
            case 2:
                System.out.println("enter a length and breath:");
                int l=sc.nextInt();
                int b=sc.nextInt();
                System.out.println(l*b);
                break;
            


        }

    }
}