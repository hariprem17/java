class Parent {
    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    void show() {
        System.out.println("Child");
    }
}
class Main{
    public static void main(String[]args)
    {
        Parent p1=new Child();
        p1.show();
    }
}