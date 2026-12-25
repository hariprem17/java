class Main
{
    public static void main(String[]args)
    {
        int []a={1,2,0,4,0,5};
        int len=a.length;
        
        int count=0;
        for(int i=0;i<len;i++)
        {
            if(a[i]==0)
            {
                count++;
                for(int j=i;j<len-1;j++)
                {
                    a[j]=a[j+1];
                }
            }
        }

        for(int k=len-count;k<len;k++)
        {
            a[k]=0;
        }

        for(int i=0;i<len;i++)
        {
            System.out.println(a[i]);
        }
    }
}