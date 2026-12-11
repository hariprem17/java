class Main{
    public static void main(String[]args)
    {
        int n=5689;
        int smallest=n%10;


        while(n>0)
        {
            int rem=n%10;
            if(rem<smallest)
            {
                smallest=rem;
            }
            n=n/10;
        }
        System.out.println(smallest);
    }
}