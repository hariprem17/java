class message{

    void send(String message)
    {
        
    }
}
class email extends message{
    
    void send(String message)
    {
        System.out.println("mail:"+message);
    }
}
class sms extends message{

    void send(String message)
    {
        System.out.println("sms:"+message);
    }
}
class push extends message{

    void send(String message)
    {
        System.out.println("push:"+message);
    }
}
class call{
    static void sendnot(message m,String message)
    {
        m.send(message);
    }
}
class Main{
    
    public static void main(String[] args)
    {
        message m1=new email();
        message m2=new sms();
        message m3=new push();

        call.sendnot(m1,"hi hari");

        
    }
}