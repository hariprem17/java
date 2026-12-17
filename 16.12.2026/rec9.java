class Main{
    static void pal(int n,int m,int a)
    { 
        if(n==0)
        {
            if(m==a)
            {
                System.out.println("pal");
            }
            else{
                System.out.println("not");
            }
            return;
        }

        int rem=n%10;
        a=a*10+rem;
        pal(n/10,m,a);
    }
    public static void main(String[]args)
    {
         pal(5435,5435,0);
    }
}