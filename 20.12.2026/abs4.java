abstract class payment{
     
     abstract void process(int amount);
     abstract void pin(int pin);
}
class upi extends payment{
    int amount;
    private int upi;
    int upiid;
    int foundid=0,founda=0;
    upi(int upiid)
    {
        this.upiid=upiid;
        this.foundid=1;
    }

    void process(int amount)
    {
        if(foundid==1)
        {
          this.amount=amount;
          founda=1;
        }
        else
        {
            System.out.println("enter upi id");
        }
    }

    void pin(int upi)
    {
        if(foundid==1 && founda==1)
        {
            System.out.println(amount+" payment success through upi id "+upiid);
        }
        else if (foundid==1 && founda==0)
        {
            System.out.println("please enter amount");
        }
    }

}
class debit extends payment{
       int amount;
       private int pin;
       int accno;
       int founda=0;
       debit(int accno)
       {
         this.accno=accno;
       }

       void process(int amount)
       {
         this.amount=amount;
         founda=1;
       }

       void pin(int pin)
       {
          if(founda==1)
          {
            System.out.println(amount+" payment is process through card :account no: "+accno);
          }
          else
          {
            System.out.println("please enter amount");
          }
       }

}

class Main{
    public static void main(String[]args)
    {
         payment p1=new upi(7207);
         p1.process(10000);
         p1.pin(3801);
         
         payment p2=new debit(2027);
         p2.process(20000);
         p2.pin(2501);
    }
}