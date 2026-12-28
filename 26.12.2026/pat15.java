class Main
{
    public static void main(String[]args)
    {
        int n=5;
        int l;
        for(int j=0;j<2*n-1;j++)
        {
            if(j>=n)
            {
                l=n+(n-j)-2;
            }
            else
            {
                l=j;
            }

               for(int k=0;k<2*n;k++)
               {
                  if(k<=l || k>=(2*n)-l-1 )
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
