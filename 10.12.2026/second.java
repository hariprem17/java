class Main{
    public static void main(String[] args) {
        int a=54321;
        int first=-1;
        int second=-1;

        while(a>0)
        {
            int rem=a%10;
            if(rem>first){
                second=first;
                first=rem;
            }
            else if(rem<first && rem>second)
            {
                second=rem;
            }
            a=a/10;
        }
        System.out.println(second);

        
    }
}