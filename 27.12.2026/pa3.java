class Main
{
    public static void main(String[]args)
    {
        int n=4;
        int h=1;
        for(int i=0;i<n;i++)
        {
            for(int s=0;s<n-i-1;s++)
            {
                System.out.print("  ");
            }
            for(int j=0;j<i+1;j++)
            {
                System.out.print(h+"  ");
                h++;
            }
            System.out.println();
        }
    }
}