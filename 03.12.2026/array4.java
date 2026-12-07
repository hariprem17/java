import java.util.Scanner;
class Main{
    
    int []a;
    int size;
    int largest;
    int secLarg;
    Main(int []a,int size)
    {
        this.a=a;
        this.size=size;
    }
    

    void largest(){
        int largest=a[0];
        int secLarg=largest;
    for(int i=1;i<size;i++)
    {
        if(a[i]>largest)
        {
            secLarg=largest;
            largest=a[i];

        }
        else if(a[i]>secLarg && a[i]<largest)
        {
            secLarg=a[i];
        }
    }
    System.out.println(secLarg);
    }

   

    public static void main(String[]args)
    {
        int []a=new int[5];
        Scanner sc=new Scanner(System.in);
        int size=a.length;
        for(int i=0;i<size;i++)
        {
          System.out.println("enter number:"+i);
          a[i]=sc.nextInt();
        }
        Main obj=new Main(a,size);
        obj.largest();
      
    }
}