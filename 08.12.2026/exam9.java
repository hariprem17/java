//Check whether a student passed both Maths and Science (marks >= 40 in both).

class Main{
    public static void main(String[] args) {
        int maths=25;
        int science=78;

        if(maths>=40 && science>=40)
        {
            System.out.println("passed both");
        }
        else{
            System.out.println("not passed both");
        }
    }
}