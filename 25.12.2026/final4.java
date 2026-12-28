class patient
{
    final int id;
    static private int ids=0;
    private String name;
    private int age;
    private int room;
    patient(String name,int age,int room)
    {
        this.id=++ids;
        this.name=name;
        this.age=age;
        this.room=room;
    }
    
    void setname(String name)
    {
        this.name=name;
    }

    void setage(int age)
    {
        this.age=age;
    }

    void setroom(int room)
    {
        this.room=room;
    }
    void display()
    {
        System.out.println(id+":"+name+":"+age+":"+room);
    }
}
class Main
{
    public static void main(String[]args)
    {
        patient p1=new patient("arun",45,5001);
        p1.display();
        p1.setname("akil");
        p1.display();
    }
}