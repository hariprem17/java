class vehicle{
    public int speed=200;
}
class car extends vehicle{

    void display()
    {
        System.out.println(speed);
    }
}

class Main{
    public static void main(String[]args)
    {
        car obj=new car();
        obj.display();
    }
}