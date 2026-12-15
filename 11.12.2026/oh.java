class Main{
    public static void main(String[] args) {
        int n=725;
        int k=0;
        int sum=0;
        while(n>0)
        {
            int cal=1;
            int rem=n%10;
            for(int i=0;i<k;i++)
            {
                 cal=cal*8;
            }
            k++;
            int result=rem*cal;
            sum=sum+result;
            n=n/10;
        }
        System.out.println(sum);
        
        String hex=" ";
        while(sum>0)
        {
            int rem1=sum%16;
            if(rem1>=0 && rem1<=9)
            {
                hex=rem1+hex;
            }
            else if(rem1>=10)
            {
                hex=(char)(rem1-10+'A')+hex;
            }
            sum=sum/16;
        }
        System.out.println(hex);
    }
}
