abstract class animal{

    void sound(){
        
    }
}
class dog extends animal{
    void sound()
    {
        System.out.println("barks");
    }
}
class Main{
    public static void main(String[]args)
    {
        animal a1=new dog();
        a1.sound();
    }
}