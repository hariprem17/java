class Main{
    int a,b;
    Main(int a,int b)
    {
        this.a=a;
        this.b=b;
    }

    void display()
    {
        int area=a*b;
        System.out.println(area);
    }
    public static void main(String[] args) {
      int a=10;
      int b=20;
      Main obj=new Main(a,b);
      obj.display();
    }
}