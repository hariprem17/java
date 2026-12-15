class Main{
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int s=0;s<n-i;s++)
            {
                System.out.print(" ");
            }
            for(int j=i;j>0;j--)
            {
                System.out.print(j);
            }
            for(int k=2;k<=i;k++)
            {
                System.out.print(k);
            }
            System.out.println();
        }
    }
}