class Main{
    public static void main(String[] args) {
        int b=1101011011;
        int k=0;
        int sum=0;

        while(b>0)
        {
            int rem=b%10;
            int cal=1;

            for(int j=0;j<k;j++)
            {
                cal=cal*2;
            }
            k++;

            int result=rem*cal;
            sum=sum+result;
            b=b/10;
        }
        System.out.println(sum);

        String hex="";
        
        while(sum>0)
        {
            int rem=sum%16;
            
            if(rem>=10)
            {
                hex=(char)(rem-10+'A')+hex;
            
            }
            else 
            {
                hex=rem+hex;
                
            }
            sum=sum/16;

            

        }
        System.out.println(hex);

    }
}