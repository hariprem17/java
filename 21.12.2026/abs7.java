abstract class home{
    abstract void operation(String operation);
    abstract void adjust(int adjust);
}
class light extends home{
    int on=0;
    int bright=50;
    void operation(String operation)
    {
       if(operation.equals("on"))
       {
          if(on==0)
          {
          System.out.println("lights on with brightness "+bright+" %");
          on=1;
          }
       }
       else if(operation=="off")
       {
         if(on==1)
         {
            System.out.println("lights off");
            on=0;
         }
         else
         {
            System.out.println("lights already in off");
         }

       }
    }

    void adjust(int adjust)
    {
       if(on==1)
       {
        this.bright=adjust;
        System.out.println("light brightness is increase for "+bright+" %");
       }
       else{
        System.out.println("lights in off ,cant adjust brightness");
       }
    }
}

class air extends home
{
   int on=0;
   int cool=20;
    void operation(String operation)
    {
      if(operation.equals("on"))
       {
          if(on==0)
          {
          System.out.println("AC on with "+cool+" cool");
          on=1;
          }
       }
       else if(operation=="off")
       {
         if(on==1)
         {
            System.out.println("AC off");
            on=0;
         }
         else
         {
            System.out.println("AC already in off");
         }

       }
    }

    void adjust(int adjust)
    {
       if(on==1)
       {
        this.cool=adjust;
        System.out.println("Ac cooling is increase for "+cool+" %");
       }
       else{
        System.out.println("Ac in off ,cant adjust cooling");
       }
    }
}

class Main{
    public static void main(String[]args)
    {
        home h1=new light();
        h1.operation("off");
        h1.operation("on");
        h1.operation("off");
        h1.operation("off");
        h1.operation("on");
        h1.adjust(70);
        home h2=new air();
        h2.operation("off");
        h2.operation("on");
        h2.operation("off");
        h2.adjust(18);
    }
}