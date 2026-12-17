class Main{

    static void count(int n,int count)
    {
        if(n==0)
        {
           return;
        }
        count=count+1;
        count(n/10,count);
        System.out.println(count);
    }
    public static void main(String[]args)
    {
         count(54321,0);
    }
}