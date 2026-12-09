class Main{
    int i;
    byte b;
    long l;
    short s;
    float f;
    double d;
    char c;
    boolean bo;
    String st;

    public void print()
    {
        System.out.println(i);
        System.out.println(b);
        System.out.println(l);
        System.out.println(s);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(bo);
        System.out.println(st);
    }


    public static void main(String[]args)
    {
        Main obj=new Main();
        obj.print();
    }
}