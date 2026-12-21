abstract class student{
    abstract void mark();
   
}
class java extends student{
    void mark()
    {
        System.out.println("java");
    }
}
class maths extends student{
    void mark()
    {
        System.out.println("maths");
    }
}
class Main{
    public static void main(String[]args)
    {
        student s1=new java();
        s1.mark();
    }
}