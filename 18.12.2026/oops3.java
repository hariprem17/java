class gym{
     
     static int num=10000;
     int bookno;
     String name;
     long cont;
     String date;
     gym(String name,long cont,String date)
     {
        this.bookno=++num;
        this.name=name;
        this.cont=cont;
        this.date=date;
     }

     void display()
     {
        System.out.println(bookno+":"+name+":"+cont+":"+date);
     }

}
class mon extends gym{
     int price;
     mon(String name,long cont,String date)
     {
        super(name,cont,date);
        this.price=1000;
     }

     void display()
     {
        super.display();
        System.out.println("payment details:"+price);
        
     }
}
class year extends gym{
      int price;
     year(String name,long cont,String date)
     {
        super(name,cont,date);
        this.price=20000;
     }

     void display()
     {
        super.display();
        System.out.println("payment details:"+price);
        
     }

}
class Main{
    public static void main(String[]args)
    {
        mon m1=new mon("haree",6381155433L,"18-12-2026");
        m1.display();
    }
}