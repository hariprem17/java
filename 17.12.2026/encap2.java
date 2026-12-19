class person{
    private int age=00;

    void set(int age)
    {
        if(age>0)
        {
         this.age=age;
        }
    }
    int get()
    {
        return age;
    }
    
    public static void main(String[]args)
    {
        person obj=new person();
        obj.set(0);
        System.out.println(obj.get());
    }
}