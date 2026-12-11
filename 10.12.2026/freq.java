class Main{
    public static void main(String[] args) {
        int a=234253;
        
        int visited=0;

        while(a>0)
        {
            int rem=a%10;
            int count=0;
            int found=0;
            int temp=visited;
            while(temp>0)
            {
                int rem2=temp%10;
                if(rem2==rem)
                {
                    found=1;
                }
                temp=temp/10;
            }
            if(found==0)
            {
                int k=a;
                int rem1=0;
            while(k>0)
            {
                rem1=k%10;
                if(rem1==rem)
                {
                    count=count+1;
                }
                k=k/10;  
            }
            visited=(visited*10)+rem;
            System.out.println("frequency of"+rem+"="+count);
            
            }
            
            a=a/10;
            
            
        }
    }
}