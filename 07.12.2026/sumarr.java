import java.util.Scanner;
class Main{
    int []a;
    int size;
    Main(int []a,int size)
    {
        this.a=a;
        this.size=size;
    }

    void display(){
        for(int i=0;i<size;i++)
       {
        System.out.println(a[i]);
       }
    }

 public static void main(String[]args)
 {
    int []a=new int[10];
    Scanner sc=new Scanner(System.in);
    
    for(int i=0;i<5;i++){
        System.out.println("Enter a number:"+i);
        a[i]=sc.nextInt();
    }

    int size=a.length;
    System.out.println(size);

    Main obj=new Main(a,size);
    obj.display();
    

 }
}
