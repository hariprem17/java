import java.util.Scanner;
class Main{
    int []a;
    int size;
    int fsmall,ssmall,tsmall;
    Main(int []a,int size)
    {
        this.a=a;
        this.size=size;
    }

    void smallest()
    {
        int fsmall=a[0];
        int ssmall=a[1];
        int tsmall=a[1];

        if(fsmall>ssmall)
           {
            int temp=ssmall;
            ssmall=fsmall;
            fsmall=temp;
           }
        for(int i=2;i<size;i++)
        {
           
           if(a[i]<fsmall && a[i]<ssmall)
           {
            tsmall=ssmall;
            ssmall=fsmall;
            fsmall=a[i];
           }
           else if(a[i]<fsmall && a[i]>ssmall)
           {
            tsmall=ssmall;
            ssmall=a[i];
           }
        }
        System.out.println(tsmall);
    }



    public static void main(String[]args)
    {
        int []a=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++)
        {
            System.out.println("enter a number:"+i);
            a[i]=sc.nextInt();
        }
            int size=a.length;
            Main obj=new Main(a,size);
            obj.smallest();
        }
    }
