class Main{

    static int fib(int i)
    {
        if(i<=1)
        {
            return i;
        }

        return fib(i-1)+fib(i-2);
    }
    public static void main(String[]args)
    {
        for(int i=0;i<10;i++)
        {
            System.out.print(fib(i)+" ");
        }
    }
}