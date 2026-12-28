final class exam
{
    String name;
    int marks;
    int pass;
    exam(String name,int marks,int pass)
    {
        this.name=name;
        this.marks=marks;
        this.pass=pass;
    }

    void display()
    {
        System.out.println(name+":"+marks+":"+pass);
    }
}
class Main
{
    public static void main(String[]args)
    {
        exam e1=new exam("full portion",500,300);
        e1.display();
    }
}