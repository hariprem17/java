class Main{
    private int marks;
    String name;
    public int rollno;

    private void displayMarks()
    {
        marks=99;
        System.out.println("Marks:"+marks);
    }
    void name()
    {
        name="haree";
        System.out.println("Name:"+name);
    }
    public void rollno()
    {
        rollno=7207;
        System.out.println("Rollno:"+rollno);
    }

    public void displayPrivate()
    {
        displayMarks();
    }

    public static void main(String[]args)
    {
        Main obj=new Main();
        obj.displayPrivate();
        obj.rollno();
        obj.name();
    }
}