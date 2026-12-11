class Main{
    public static void main(String[] args) {
        int a=3873;
        int n=a;
        int rev=0;

        while(n>0)
        {
            int rem=n%10;
            rev=(rev*10)+rem;
            n=n/10;
        }
        

        if(rev==a)
        {
            System.out.println("palindrome");
        }
    }
}