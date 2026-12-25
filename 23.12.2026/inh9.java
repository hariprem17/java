interface A {
    void display();
}

interface B {
    void display();
}

class c implements A, B {
    public void display() {
        System.out.println("Implemented both A and B");
    }
}
class Main
{
    public static void main(String[]args)
    {
        c obj=new c();
        obj.display();
    }
}