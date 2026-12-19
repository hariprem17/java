class bank{
    private int bal;
    bank(int bal){
        this.bal=bal;
    }

    public int getBalance()
    {
        return bal;
    }

    public static void main(String[]args)
    {
        bank obj1=new bank(5000);
        bank obj2=new bank(10000);
        System.out.println(obj1.getBalance());
        System.out.println(obj2.getBalance());
    }
}