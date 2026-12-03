class Main{
    int x,n;
    Main(int a,int b){
        x=a;
        n=b;
    }

    void display()
    {
        float power=1;
        float sum=0;
        for(int i=1;i<=n;i++)
        {
            power=power*x;
            sum=sum+(1/power);
        }
        System.out.println(sum);
    }

    public static void main(String[]args)
    {
        Main obj=new Main(2,10);
        obj.display();
    }
}