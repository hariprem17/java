class Main{
    public static void main(String[] args) {
        int n=12345;
        int rev=0;

        int last=n%10;

        while(n>0)
        {
            int rem=n%10;
            rev=(rev*10)+rem;
            n=n/10;
        }

        int first=rev%10;

        System.out.println(first);
        System.out.println(last);

        

    }
}