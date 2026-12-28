class Main
{
    public static void main(String[]args)
    {
        int n=3;
        int l;
        for(int i=-n;i<=n;i++)
        {
            if(i<0)
            {
                l=-i;
            }
            else
            {
                l=i;
            }
            for(int s=0;s<l;s++)
            {
                System.out.print("  ");
            }
            for(int j=0;j<=2*(n-l);j++)
            {
                if(j==0 ||j==2*(n-l))
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}