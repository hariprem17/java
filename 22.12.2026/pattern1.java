class Main{
    public static void main(String[]args)
    {
        int n=7;
        int left=0;
        int right=n-1;
        int top=0;
        int bottom=n-1;
        int [][]a=new int[n][n];
        int k=4;

        while(left<=right && top<=bottom)
        {
           for(int i=left;i<=right;i++)
           {
              a[top][i]=k;
           }
           top++;

           for(int j=top;j<=bottom;j++)
           {
             a[j][right]=k;
           }
           right--;

           for(int d=right;d>=left;d--)
           {
            a[bottom][d]=k;
           }
           bottom--;
           for(int l=bottom;l>=top;l--)
           {
            a[l][left]=k;
           }
           left++;
           
           k--;

        }

        for(int i=0;i<7;i++)
        {
            for(int j=0;j<7;j++)
            {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
    }
}