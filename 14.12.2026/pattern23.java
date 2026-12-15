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
            for(int j=0;j<i;j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}