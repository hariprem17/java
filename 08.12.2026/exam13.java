class Main{
    public static void main(String[] args) {
        int age=18;
        boolean licence=false;

        if(age>=18)
        {
            if(licence){
                System.out.println("allow driving");
            }
            else{
                System.out.println("not allow");
            }
        }
        else{
            System.out.println("not allow");
        }
    }
}