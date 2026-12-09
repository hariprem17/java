class Main{
    static int count=0;
    public static void main(String[] args) {
        {
            Main obj1=new Main();
            Main obj2=new Main();

            obj1.count++;
            System.out.println(obj1.count);
            obj2.count++;
            System.out.println(obj2.count);
        }
    }
}