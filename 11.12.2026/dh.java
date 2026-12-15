class Main{
    public static void main(String[]args)
    {
        int a=750;
        String hex="";
        while(a>0)
        {
            int rem=a%16;
            
            if(rem>=10)
            {
             hex=(char)(rem-10+'A')+hex;
            }
            else
            {
                hex=rem+hex;
            }
            a=a/16;
        }
        System.out.println(hex);
    }
}