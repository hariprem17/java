class Main{
    int l,b;
    Main(int a)
    {
       l=a;
       b=a;
    }
    Main(int l,int b)
    {
        this.l=l;
        this.b=b;
    }

    void display()
    {
        System.out.println(l*b);
    }

    public static void main(String[]args)
    {
        Main obj=new Main(5);
        Main obj1=new Main(5,6);

        obj.display();
        obj1.display();
    }
}