class Main{
    int sum=0;
    void sum(int n)
    {
        if(n==0)
        {
            System.out.println(sum);
            return;
        }

        sum=sum+n%10;

        sum(n/10); 

    }
    public static void main(String[]args)
    {
       Main obj=new Main();
       obj.sum(12345);
    }
}