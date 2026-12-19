class student{
    String name;
    int reg;
    int java,c,ds;
    student(String name,int reg,int java,int c,int ds)
    {
        this.name=name;
        this.reg=reg;
        this.java=java;
        this.c=c;
        this.ds=ds;
    }

    void get()
    {
        System.out.println(name+":"+reg+":"+java+":"+c+":"+ds);
    }

    void setjava(int java)
    {
        this.java=java;
    }

    void setc(int c)
    {
        this.c=c;
    }

    void setds(int ds)
    {
        this.ds=ds;
    }
}
class Main{
    public static void main(String[]args)
    {
        student s=new student("hari",60,89,99,97);
        s.get();
        s.setjava(100);
        s.setds(100);
        s.get();
    }
}