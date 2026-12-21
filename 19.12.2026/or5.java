class vehicle{
    int vehno;
    String model;
    int start=0;
    double mileage;
    vehicle(int vehno,String model)
    {
        this.vehno=vehno;
        this.model=model;
    }
    void start()
    {
       System.out.println("vehile start");
    }
    void calculate(double km,double litre)
    {
        System.out.println("vehile calculate");
    }
    void details()
    {
         System.out.println("vehile details");
    }
    void off()
    {
        start=0;
    }
    
}
class petrol extends vehicle{

    petrol(int vehno,String model)
    {
        super(vehno,model);
    }
    void start()
    {
        start=1;
        System.out.println("engine started");
    }
    void calculate(double km,double litre)
    {
        mileage=km/litre;
        System.out.println("mileage:"+mileage);
    }
    void details()
    {
        System.out.println(vehno+":"+model+":"+mileage+":"+((start==1)?"vehicle on":"vehicle off"));
    }
    void off()
    {
        start=0;
    }
}
class Main{
    public static void main(String[]args)
    {
        vehicle v1=new petrol(3801,"bmw");
        v1.start();
        v1.calculate(10,4);
        v1.details();
        v1.off();
        v1.details();
    }
}