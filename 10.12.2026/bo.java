//binary to ocatl
class Main{
      public static void main(String[]args)
      {
        int a=1111000110;
        int k=a;
        int count=0;
        int sum=0;
        while(a>0)
        {
            int rem=a%10;
            int cal=1;
            
            if(rem==1){
                for(int i=0;i<count;i++)
                {
                    cal=cal*2;
                }
                sum=sum+cal;    
            }
            count++;
            a=a/10;
        }
      
        int octal=0;
        int place=1;
        while(sum>0)
        {
            int rem1=sum%8;
            octal=octal+(rem1*place);
            place=place*10;
            sum=sum/8;
        }
        System.out.println("octal of"+k+":"+octal);
      }
}