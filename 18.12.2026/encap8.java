class atm{
    int accno;
    private int pin;
    int bal;
    atm(int accno,int pin,int bal)
    {
        this.accno=accno;
        this.pin=pin;
        this.bal=bal;
    }

    void set(int opin,int npin)
    {
         int count=0;
         int pin1=npin;
            while(pin1>0)
            {
               pin1=pin1/10;
               count++;
            }

        if(pin==opin && count==4)
        {
            pin=npin;
            System.out.println("pin changed success");
        }
        else
        {
            System.out.println("you entered pin incorrect");
        }
    }

    void balance(int pin,atm obj)
    {
        if(this.pin==pin)
        {
            System.out.println(obj.bal);
        }
        else
        {
            System.out.println("wrong pin");
        }
    }
}
class Main{
    public static void main(String[]args)
    {
          atm c1=new atm(123,3801,30000);
          c1.balance(3801,c1);

          c1.set(3801,2027);
          c1.balance(3801,c1);
          c1.balance(2027,c1);
          System.out.println(c1.pin);

          

    }
}