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
        
                for(int k=0;k<i*2+1;k++)
                {
                    if(k==0 || k==(i*2+1)-1 ||i==n-1)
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
