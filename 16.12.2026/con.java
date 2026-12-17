class Main{
    
    int age;
    Main(int age)
    {
        age=age;   
    }
    void display()
    {
      System.out.print(age);
    }
    public static void main(String[]args)
    {
        Main s=new Main(10);
        s.display();
    }
}