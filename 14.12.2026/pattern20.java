class Main{
    public static void main(String[]args)
    {
        int n=5;
        int l;
        for(int i=1;i<=2*n-1;i++){
            if(i<=n)
            {
                l=i;
            }
            else{
                l=2*n-i;
            }
            for(int j=1;j<=n-l;j++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=2*l-1;k++)
            {
                if(k==1 || k==2*l-1)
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