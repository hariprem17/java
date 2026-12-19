class student
{
    private String name;
    private int age;

    void set(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    String getname()
    {
        return name;
    }
    int getage(){
        return age;
    }

    public static void main(String[]args)
    {
        student obj=new student();
        obj.set("hari",19);
        System.out.println(obj.getname());
        System.out.println(obj.getage());
    }
}