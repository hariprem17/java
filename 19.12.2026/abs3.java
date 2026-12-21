abstract class transport{

    abstract void book(int amount,int noseat);
    
    abstract void cancel();
    
    abstract void display();
   
}
class flights extends transport{
    String name;
    static int bookid=1000;
    int amount;
    int noseat;
    int foundf=0,foundb=0,foundc=0;

    flights(String name)
    {
        foundf=1;
        this.name=name;
    }

    void book(int amount,int noseat)
    {
        this.amount=amount;
        this.noseat=noseat;
        foundb=1;
       if(foundf==1)
       {
        System.out.print("your booked seats are:");
        for(int i=0;i<noseat;i++)
        {
            System.out.print(++bookid+" ");
        }
        System.out.println();
       }
    }

    void cancel()
    {
        foundc=1;
        if(foundb==1)
        {
          System.out.println("your ticket canceled");
          foundb=0;
        }
        else
        {
            System.out.println("you not booked");
        }
    }

    void display()
    {
        if(foundb==1 || foundc==1)
        {
         System.out.println(name+":"+noseat+":"+amount+":"+((foundb==1)?"booked":((foundc==1)?"canceled":"not booked")));
        }
        else
        {
            System.out.println("not booked");
        }
    }

}
class Main{
    public static void main(String[]args)
    {
        transport t1=new flights("hari");
        t1.display();
        t1.book(2000,2);
        t1.display();
        t1.cancel();
        t1.display();
    }
}