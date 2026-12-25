class Main{
    int count(int n)
    {
        if(n==0)
        {
            return 0;
        }

        return 1+count(n/10);
    }
    public static void main(String[]args)
    {
         Main m1=new Main();
         System.out.println(m1.count(123456));
    }
}