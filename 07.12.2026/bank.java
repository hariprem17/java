class banking{
    void fundTransfer(long accNum,double amount)
    {
      System.out.println("Account number:"+accNum);
      System.out.println("Amount:"+amount);
      System.out.println("transfer via:NEFT");
      System.out.println("Transaction fee:0");
    }
    void fundTransfer(String upiId,double amount)
    {
      System.out.println("UPI ID:"+upiId);
      System.out.println("Amount:"+amount);
      System.out.println("transfer via:UPI");
      if(amount<100000)
      {
        System.out.println("Fund transfer accepted");
      }
      else
      {
        System.out.println("Fund transfer rejected");
      }
    }
    void fundTransfer(long accNum,double amount,boolean isImmediate)
    {
      System.out.println("Account number:"+accNum);
      System.out.println("Amount:"+amount);
      if(isImmediate==true)
      {
        double fee=5+(5*(18/100.0));
        System.out.println("transfer via:IMBS");
        System.out.println("Transction Fee:"+fee+"/-");
      }
      else
      {
        fundTransfer(accNum,amount);
      }
    }
    void fundTransfer(String mobileNo,int amount)
    {
      System.out.println("Mob num:"+mobileNo);
      System.out.println("Amount:"+amount);
      System.out.println("transfer via:Mobile banking");
    }

    public static void main(String[]args)
    {
        banking obj=new banking();
        obj.fundTransfer(7845486938L,200000.0d);
        obj.fundTransfer("hari@upi",99000.0d);
        obj.fundTransfer(7845486938L,200000.0d,true);
        obj.fundTransfer("6383120790",10000);

    }
}