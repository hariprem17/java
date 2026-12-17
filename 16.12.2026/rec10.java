class Main{

    static void power(int a,int b,int c)
    {
        if(b==0)
        {
            System.out.println(c);
            return;
        }

        c=c*a;

        power(a,b-1,c);
    }
    public static void main(String[]args)
    {
        power(9,3,1);
    }
}