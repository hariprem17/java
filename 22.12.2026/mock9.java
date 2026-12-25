class Main{
    
    int fact(int n)
    {
        if(n==1)
        {
            return 1;
        }

        return n*fact(n-1);
    }

    public static void main(String[]args)
    {
        Main m1=new Main();
        System.out.println(m1.fact(10));
    }
}