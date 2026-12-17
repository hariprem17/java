class Main{

    static void rev(int n,int rev)
    {
        if(n==0)
        {
            System.out.println(rev);
            return;
        }
        int rem=n%10;
        rev=rev*10+rem;
        
        rev(n/10,rev);
    }
    public static void main(String[]args)
    {
      rev(12345,0);
    }
}