class Main{
    public static void main(String[] args) {
        
        int a=12;
        int b=89;
        int bool=0;
        int i=a;
        while(bool==0)
        {
            if(i%a==0 && i%b==0)
            {
                System.out.println("lcm :"+i);
                bool=1;
                
            }
            else{
                i++;
            }
        }


    }
}