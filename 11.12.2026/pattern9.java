class Main{
    public static void main(String[] args) {
        int n=7;
        for(int i=0;i<n;i++){
            for(int s=n-i-1;s>=0;s--)
            {
                System.out.print("  ");
            }
            for(int j=1;j<=2*i+1;j++)
            {
                System.out.print("* ");
            }
            
            System.out.println();
        }
        for(int k=0;k<n;k++)
            {
                for(int s=0;s<=k+1;s++)
                {
                    System.out.print("  ");
                }
                for(int h=2*(n-k-2)+1;h>0;h--)
                {
                    System.out.print("* ");
                }
                System.out.println();
            }

    
    }
}