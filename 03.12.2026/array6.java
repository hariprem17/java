import java.util.Scanner;
class Main{
    int []a;
    int size;
    int n;
    
    Main(int []a,int size,int n){
        this.a=a;
        this.size=size;
        this.n=n;
    }
    
    void calculate()
    {
     int []b=new int[n];
    for(int i=0;i<n;i++)
    {
        b[i]=a[i];
    }

    for(int j=0;j<n;j++)
    {
     for(int i=n-j;i<size;i++)
     {
        a[i-1]=a[i];
     }
    }

    for(int i=0;i<n;i++)
    {
        a[size-n+i]=b[i];
    }

    }
    void display()
    {
    for(int i=0;i<size;i++)
    {
        System.out.print(a[i]+" ");
    }
    }
    


    public static void main(String[]args)
    {
        int []a={10,20,30,40,50};
        int size=a.length;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextInt();

        Main obj=new Main(a,size,n);
        obj.calculate();
        obj.display();

    }
}