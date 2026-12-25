interface fine
{
    void fine(int days,String type);
}
class late implements fine
{
    int amount;
    public void fine(int days,String type)
    {
      if(days>0)
      {
        if(type.equals("student"))
        {
            amount=days*2;
        }
        else if(type.equals("teacher"))
        {
            if(days>7)
            {
                amount=(days-7)*1;
            }
        }

        System.out.println(amount);
      }
      else
      {
        System.out.println("invalid days");
      }
    }
}

class Main
{
    public static void main(String[]args)
    {
        late l1=new late();
        l1.fine(5,"student");
        late l2=new late();
        l2.fine(10,"teacher");
    }
}