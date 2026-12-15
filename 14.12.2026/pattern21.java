class Main{
    public static void main(String[]args)
    {
        int n=3;
        int l;
        for(int i=1;i<=2*n-1;i++)
        {
            if(i<=n)
            {
                l=i;
            }
            else
            {
                l=2*n-i;
            }
            for(int s=0;s<l+1;s++)
            {
                System.out.print(" ");
            }

            
            
            for(int j=l;j<=2 *n - l;j++)
            {
                if(j==l ||j==2 * n - l)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
    }
}