class company{
     int age;
     private company(int age)
     {
          this.age=age;
     }

     void display()
     {
        System.out.println(age);
     }
}
class Main{
    public static void main(String[]args)
    {
        company obj=new company(19);
        obj.display();
    }
}