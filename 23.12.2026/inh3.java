interface patient
{
    void patient();
}
interface research
{
    void research();
}
interface admin
{
    void admin();
}
class doctor implements patient,research,admin
{
    public void patient()
    {
        System.out.println("handles patient");
    }
    public void research()
    {
        System.out.println("do research");
    }
    public void admin()
    {
        System.out.println("handles admin");
    }
}
class Main{
    public static void main(String[]args)
    {
        doctor d1=new doctor();
        d1.patient();
        d1.research();
        d1.admin();
    }
}