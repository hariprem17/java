class Main
{
  public static void main(String[]args)
  {
    int n=5;
    for(int i=0;i<n;i++)
    {
        for(int s=0;s<n-i-1;s++)
        {
            System.out.print("  ");
        }
        for(int j=0;j<2*i+1;j++)
        {
            
            if(j<=i)
            {
                int k=(i+1)-j;
                System.out.print(k+" ");
            }
            else
            {
                int k=j-i+1;
                System.out.print(k+" ");
            }
        }
        System.out.println();
    }
  }  
}