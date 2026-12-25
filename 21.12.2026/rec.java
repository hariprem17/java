class Main{

    int fib(int n)
    {
       if(n<=1)
       {
         return n;
       }

       return fib(n-1)+fib(n-2);

    }

public static void main(String[]args)
    {
       Main m1=new Main();

       for(int i=0;i<10;i++)
       {
        System.out.println(m1.fib(i));
       }
    }
}