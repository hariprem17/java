class university
{
    final int code;
    static int codee;
    university()
    {
        this.code=++codee;
    }
}
class dep extends university
{
    private String name;
    private String head;
    dep(String name,String head)
    {
        this.name=name;
        this.head=head;
    }

    void setname(String name)
    {
        this.name=name;
    }
    void sethead(String head)
    {
        this.head=head;
    }

    void info()
    {
        System.out.println(code+":"+name+":"+head);
    }
}
class Main
{
    public static void main(String[]args)
    {
        dep d1=new dep("cse","shankar");
        d1.info();
    }
}