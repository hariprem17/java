class Main{
    public static void main(String[]args)
    {
        int n=5;
        int l;
        for(int i=1;i<=2*n-1;i++)
        {
            if(i<=n)
            {
                l=i;
            }
            else{
                l=2*n-i;
            }
            for(int s=0;s<n-l;s++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=l;j++)
            {
                System.out.print(j);
            }
            for(int k=l-1;k>0;k--)
            {
                System.out.print(k);
            }
            System.out.println();
        }
    }
}