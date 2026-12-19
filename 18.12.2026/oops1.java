class parkingcar{
    static int spno;
    int spno1;
    int vehno;
    int charge;
    int time;
    int total;
    boolean park;
    parkingcar(int vehno,int time)
    {
        this.total=total+1;
        this.spno1=++spno;
        this.vehno=vehno;
        this.charge=500;
        this.time=time;
        this.park=true;
    }

    void display()
    {
        if(park==true)
        {
           int cost=time*charge;
           System.out.println(vehno+"is parked at"+spno1+"A and total charge is:"+cost);
        }
        else
        {
            System.out.println(vehno+"leaves");
        }
    }

    void leave()
    {
        park=false;
    }
}
class parkingbike{
    static int spno;
    int spno1;
    int vehno;
    int charge=300;
    int time;
    int total=0;
    boolean park;
    parkingbike(int vehno,int time)
    {
        this.total=total+1;
        this.spno1=++spno;
        this.vehno=vehno;
        this.charge=300;
        this.time=time;
        this.park=true;
    }
    void display()
    {
        if(park==true)
        {
           int cost=time*charge;
           System.out.println(vehno+"is parked at:"+spno1+"B and total charge is:"+cost);
        }
        else
        {
            System.out.println(vehno+"leaves");
        }
    }

    void leave()
    {
        park=false;
    }
}

class Main{
    public static void main(String[]args)
    {
        parkingcar s1=new parkingcar(7201,2);
        s1.display();
        parkingbike s2=new parkingbike(7202,4);
        s2.display();
        s1.leave();
        s1.display();
        parkingcar s3=new parkingcar(7203,4);
        s3.display();
    }
}