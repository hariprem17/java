interface approval
{
    void approval(int age,int score,int salary,int emi);
}
class loan implements approval
{

    public void approval(int age,int score,int salary,int emi)
    {
        int salary1=(salary*40)/100;

        if((age>=21 && age<=60) && (score>=700) && (emi<salary1))
        {
            System.out.println("loan approved");
        }
        else
        {
            System.out.println("loan rejects");
        }
    }
}
class Main
{
    public static void main(String[]args)
    {
        loan l1=new loan();
        l1.approval(22,800,10000,3000);
        loan l2=new loan();
        l2.approval(22,800,10000,5000);
        loan l3=new loan();
        l3.approval(22,600,10000,3000);
        loan l4=new loan();
        l4.approval(20,800,10000,3000);

    }
}