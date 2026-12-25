class Main{
    int sum(int n)
    {
        if(n==0)
        {
            return 0;
        }

        return (n%10)+sum(n/10);
    }
    public static void main(String[]args)
    {
        Main m1=new Main();
        System.out.println(m1.sum(12345));
    }
}