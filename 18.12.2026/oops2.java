class cinema{
    static int bono=1000;
    int bookno;
    String name;
    String movie;
    int seat;
    cinema(String name,String movie,int seat)
    {
        this.bookno=++bono;
        this.name=name;
        this.movie=movie;
        this.seat=seat;
    }

    void display()
    {
        System.out.println(bookno+":"+name+":"+movie+":"+seat);
    }


}
class reg extends cinema{
    int price;
    reg(String name,String movie,int seat)
    {
        super(name,movie,seat);
        this.price=100;
    }

    void display()
    {
        super.display();
        System.out.println(seat*price);
    }

}
class pre extends cinema{
    int price;
    pre(String name,String movie,int seat)
    {
       super(name,movie,seat); 
       this.price=200;
    }

    void display()
    {
        super.display();
        System.out.println(seat*price);
    }

}
class Main{
    public static void main(String[]args)
    {
        reg r1=new reg("hari","jailer",2);
        r1.display();
    }
}