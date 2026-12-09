import java.util.Scanner;
class Main{
    String n;
    static Scanner sc=new Scanner(System.in);
    Main(String n)
    {
        this.n=n;
        
    }
    
    void display()
    {
        if(n.equals("student")){
            String name=sc.nextLine();
            int age=sc.nextInt();

            System.out.println(name);
            System.out.println(age);
        }
        else{
            System.out.println("not Student");
        }

    }
    public static void main(String[]args)
    {
      
       String n=sc.nextLine();

       Main a=new Main(n);
       a.display();

    }
}