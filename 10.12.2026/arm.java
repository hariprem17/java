class Main{
    public static void main(String[] args) {
        
        for(int i=1;i<=1000;i++)
        {
            int sum=0;
            int a=i;
            while(a>0)
            {
                int rem=a%10;
                int cube=rem*rem*rem;
                sum=sum+cube;
                a=a/10;
            }
            if(sum==i)
            {
                System.out.println(i);
            }
        }
    }
}