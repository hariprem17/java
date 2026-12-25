class Main{

    int power(int a,int n)
    {
        if(n==0)
        {
            return 1;
        }
        return a*power(a,n-1);
    }
    public static void main(String[]args)
    {
        Main m1=new Main();
        System.out.println(m1.power(2,3));
    }
}