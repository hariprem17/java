interface student
{
    void teach();
}
interface research
{
    void conduct();
}
interface guidee
{
    void guide();
}
class teacher implements student,research,guidee
{
    public void teach()
    {
        System.out.println("teach student");
    }
    public void conduct()
    {
        System.out.println("conduct research");
    }
    public void guide()
    {
        System.out.println("guide students");
    }
}
class Main
{
    public static void main(String[]args)
    {
        student s1=new teacher();
        research r1=new teacher();
        guidee g1=new teacher();
        s1.teach();
        r1.conduct();
        g1.guide();
    }
}