class Main{
    public static void main(String[] args) {
        int a=40585;
        int sum=0;
        

        while(a>0)
        {
            int rem=a%10;
            int fact=1;
            for(int i=rem;i>0;i--)
            {
                fact=fact*i;
            }
            sum=sum+fact;
            a=a/10;
        }
        System.out.println(sum);
    }
}