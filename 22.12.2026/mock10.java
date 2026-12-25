class Main{
    int sum(int n)
    {
       if(n==1)
       {
        return 1;
       }

       return n+sum(n-1);
    }

    public static void main(String[]args)
    {
        Main m1=new Main();
        System.out.println(m1.sum(10));
    }
}