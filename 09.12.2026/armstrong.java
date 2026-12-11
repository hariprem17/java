class Main{
    public static void main(String[]args)
    {
        int n=153;
        int sum=0;

        while(n>0)
        {
            int rem=n%10;
            int cube=rem*rem*rem;
            sum=sum+cube;
            n=n/10;
        }
        System.out.println(sum);
    }
}