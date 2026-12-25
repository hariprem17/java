import java.util.Scanner;
interface eval
{
    void evaluate(char option);
}
class exam implements eval
{
    int []a={'a','c','d','a','b'};
    int i=0;
    int marks=0;
    public void evaluate(char option)
    {
        if(a[i]==option)
        {
           marks=marks+4;
           
        }
        else if(option=='-')
        {
            marks=marks+0;
        }
        else
        {
            marks=marks-1;
        }
        i++;
    }
    void display()
    {
        System.out.println(marks);
    }
}
class Main
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int n=5;
        int i=1;
        exam e1=new exam();
        while(i<=n)
        {
            String a=sc.nextLine();
            char k=(a.isEmpty()?'-':a.charAt(0));
            e1.evaluate(k);
            i++;
        }
        e1.display();
    }
}