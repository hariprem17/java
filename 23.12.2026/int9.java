interface bill
{
    void calculate_unit(int unit);
}

class home implements bill
{
    int unit;
    int amount=0;
    public void calculate_unit(int unit)
    {
      this.unit=unit;
      if(unit<100)
      {
        amount=2;
      }
      else if(unit <200)
      {
        amount=2+4;
      }
      amount=(100*2)+(100*4)+((unit-200)*6);
      System.out.println(amount);
    }
}
class Main{
    public static void main(String[]args)
    {
        home h1=new home();
        h1.calculate_unit(800);
    }
}