class vehicle{
    int regno;
    String brand;
    int rent;
    vehicle(int regno,String brand,int rent)
    {
        this.regno=regno;
        this.brand=brand;
        this.rent=rent;
    }
    vehicle()
    {
        this.regno=0;
        this.brand=null;
        this.rent=0;
    }
    vehicle(vehicle obj)
    {

        this.regno=obj.regno;
        this.brand=obj.brand;
        this.rent=obj.rent;
    }

    void display()
    {
        System.out.println(regno+":"+brand+":"+rent);
    }
}
class car extends vehicle{
    int seats;
    boolean ac;
    int day;
    car(int regno ,String brand,int rent,int seats,boolean ac,int days)
    {
        super(regno,brand,rent);
        this.seats=seats;
        this.ac=ac;
        this.day=days;
    }
    car( )
    {
        this.seats=0;
        this.ac=false;
        this.day=0;
    }
    car(car obj){
        super(obj.regno,obj.brand,obj.rent);
        this.seats=obj.seats;
        this.day=obj.day;
        this.ac=obj.ac;
    }

    void display()
    {
        super.display();
        int totalrent=(rent*day)+((rent*day)*10/100);
        System.out.println(seats+":"+ac+":"+day+":"+totalrent);
    }
}


class Main{
    public static void main(String[]args)
    {
       car c1= new car(1234,"bmw",2000,4,true,5);
       c1.display();
       car c2=new car();
       c2.display();
       car c3=new car(c1);
       c3.display();
       
    }
}