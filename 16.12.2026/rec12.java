class Main{

     static void fib(int n,int fact)
    {
        if(n==0)
        {
            System.out.println(fact);
            return;
        }
        
        fact=fact*n;
        fib(n-1,fact);
    }
    public static void main(String[]args)
    {
       fib(5,1);
    }
}