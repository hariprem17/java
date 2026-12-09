class Main{
    int a=10;
    void display()
    {
        System.out.println(a);
    }
    public static void main(String[] args) {
        {
            Main obj=new Main();
            obj.display();
        }
    }
}