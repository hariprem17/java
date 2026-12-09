class Main{
    public static void main(String[] args) {
        int marks=76;

        if(marks>=75 && marks<=100)
        {
            System.out.println("grade A");
        }
        else if(marks>60 && marks<75){
            System.out.println("Grade B");
        }
        else {
            System.out.println("fail");
        }
    }
}