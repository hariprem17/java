class Main{
    
    void gcd(int a,int b)
    {
        int c=a%b;
        if(c==0)
        {
            System.out.println(b);
            return;
        }
        a=b;
        b=c;
        gcd(a,b);

    }
    public static void main(String[]args)
    {
        Main obj=new Main();
        obj.gcd(1078,462);
    }
}