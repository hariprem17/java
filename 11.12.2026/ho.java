class Main{
    public static void main(String[]args)
    {
        String n="5C4";
        int k=0;
        
        int sum=0;

        for(int i=n.length()-1;i>=0;i--)
        {
            char a=n.charAt(i);
            int rem=0;
            int cal=1;

            for(int j=0;j<k;j++)
            {
               cal=cal*16;
            }
            k++;
            
            if(a>='0' && a<='9')
            {
                rem=a-'0';
            }
            else if(a>='A' && a<='Z')
            {
                rem=a-'A'+10;
            }

            int result=rem*cal;
            sum=sum+result;
        }
        System.out.println(sum);
        int oct=0;
        int place=1;
        while(sum>0)
        {
            int rem=sum%8;
            oct=oct+(rem*place);
            place=place*10;
            sum=sum/8;
        }
        System.out.println(oct);

    }
}