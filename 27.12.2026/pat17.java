class Main
{
    public static void main(String[]args)
    {
        int n=7;
        int [][]a=new int[n][n];
        int top=0;
        int bottom=n-1;
        int left=0;
        int right=n-1;
        int k=4;
       while(left<=right && top<=bottom)
       {
        for(int i=top ;i<=right;i++)
        {
            a[top][i]=k;
        }
        
        for(int j=top+1;j<=bottom;j++)
        {
            a[j][right]=k;
        }
        for(int m=bottom;m>=left;m--)
        {
            a[bottom][m]=k;
        }
        for(int l=bottom;l>=top;l--)
        {
            a[l][left]=k;
        }
        top++;
        left++;
        right--;
        bottom--;
        k--;
       }

       for(int i=0;i<6;i++)
       {
        for(int j=0;j<6;j++)
        {
            System.out.print(a[i][j]);
        }
        System.out.println();
       }
    }
}