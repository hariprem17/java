abstract class delivery{
      abstract void prepare(int count,String item);
}
class pizza extends delivery{

    void prepare(int count,String item)
    {
        if(item.equals("chesse"))
        {
          System.out.println("you order chesse pizza "+count);
          System.out.println("estimated time: "+count*20+" mins");
        }
        else if(item.equals("chicken"))
        {
          System.out.println("you order chicken pizza "+count);
          System.out.println("estimated time: "+count*40+" mins");
        }
        else
        {
            System.out.println("not available");
        }
    }
}
class bakery extends delivery{

    void prepare(int count,String item)
    {
        if(item.equals("biscuit"))
        {
            System.out.println("you ordered biscuit :"+count);
            System.out.println("estimated time:"+10+"mins");
        }
        else if(item.equals("puffs"))
        {
            System.out.println("you ordered puffs :"+count);
            System.out.println("estimated time:"+20+"mins");
        }
        else
        {
            System.out.println("not available");
        }
    }
}

class Main{
    public static void main(String[]args)
    {
        delivery d1=new pizza();
        d1.prepare(2,"chesse");
        d1.prepare(5,"chicken");
        d1.prepare(3,"veg");
        delivery d2=new bakery();
        d2.prepare(3,"biscuit");
        d2.prepare(2,"puffs");
        d2.prepare(1,"juice");
    }
}