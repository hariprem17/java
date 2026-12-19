class shopping{
    privatestatic int ototal;
    int total=0;
    int product;
    String name;

    shopping(String name,int product)
    {
        this.name=name;
        this.ototal=ototal+product;
        this.total=total+product;
    }

    void display()
    {
        System.out.println(name+":"+total);
    }
    static void total()
    {
        System.out.println(ototal);
    }
  
}
class Main{
    public static void main(String[]args)
    {
        shopping c1=new shopping("haree",3);
        shopping c2=new shopping("hari",4);
        shopping c3=new shopping("vet",5);
        c1.display();
        shopping.total();
        
    }
}