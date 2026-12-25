interface discount
{
    void discount(int amount,String type);
}
class purchase implements discount
{
     public void discount(int amount,String type)
     {
        if(type.equals("festival"))
        {
            if(amount>2000)
            {
                amount=amount-((amount*10)/100);
                System.out.println("discount applied 10% :"+amount);
            }
            else
            {
                System.out.println("better luck next time");
            }
        }
        else if(type.equals("member"))
        {
            if(amount>1000)
            {
                amount=amount-150;
                System.out.println("discount applied flat 150:"+amount);
            }
            else
            {
                System.out.println("better luck nexttime");
            }
        }
     }
}
class Main
{
    public static void main(String[]args)
    {
        purchase p1=new purchase();
        p1.discount(2500,"festival");
        purchase p2=new purchase();
        p2.discount(2000,"member");
        purchase p3=new purchase();
        p3.discount(200,"festival");
        purchase p4=new purchase();
        p4.discount(500,"member");

    }
}