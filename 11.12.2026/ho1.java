class Main{
    public static void main(String[] args) {
        String a="6D8";
        
        int dec=0;
        int decimal=0;
        
        
        int k=0;
        for(int i=a.length()-1;i>=0;i--)
        {
            char b=a.charAt(i);

            if(b>='0' && b<='9')
            {
               dec=b-'0';
            }
            else if(b>='A' && b<='Z')
            {
                dec=b-'A'+10;
            }
         int cal=1;
         for(int j=0;j<k;j++)
         {
            cal=cal*16;
         }
         k++;
         int result=dec*cal;
         decimal=decimal+result;
        }
        System.out.println(decimal);
        int result1=0;
        int place=1;
        while(decimal>0)
        {
            int rem3=decimal%8;
            result1=result1+(rem3*place);
            decimal=decimal/8;
            place=place*10;
        }
        System.out.println(result1);
    }
}