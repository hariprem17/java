class Main{
    private String name="haree";

    public void set(String name)
    {
        this.name=name;
    }
    public String get()
    {
        return name;
    }
}

class Main1{
    public static void main(String[]args)
    {
        Main obj=new Main();
        obj.set("hari");
        System.out.println(obj.get());
    }
}