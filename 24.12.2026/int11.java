interface charge
{
    int charge(int hours);
}
class bike implements charge
{
    int min;
    int hours;
    bike(int min)
    {
        this.min=min;
    }
    
    public int charge(int hours)
    {
        if(hours==0)
        {
            return 0;
        }

        return 10+charge(hours-1);
    }


    public void hour()
    {
        int hour=min/60;
        int mins=min%60;
        if(mins>0 && mins<60)
        {
            hours=hour+1;
        }
        else
        {
            hours=hour;
        }
       System.out.println(charge(hours));
    
    }
}

class car implements charge
{
    int hours;
    int min;
    car(int min)
    {
        this.min=min;
    }
    public int charge(int hours)
    {
        if(hours==1)
        {
            return 40;
        }


        return 20+charge(hours-1);
    }
    void hour()
    {
        int hour=min/60;
        int mins=min%60;
        if(mins>0 && mins<60)
        {
            hours=hour+1;
        }
        else 
        {
            hours=hour;
        }

        System.out.println(charge(hours));
    }
}
class Main{
    public static void main(String[]args)
    {
        bike b1=new bike(180);
        b1.hour();
        car c1=new car(170);
        c1.hour();
    }
}