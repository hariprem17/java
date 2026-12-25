import java.util.*;

class Main{

    static int count = 0;

    Main(int a){
        if(count<=3 & a==1 ){
            count++;
            System.out.println(count);
        }
        else if(count>3 || a!=1){
            System.out.println("Released");
            count--;
        }
    }
    public static void main(String[] arg){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            int a = sc.nextInt();
            Main k = new Main(a);
        }
    }
}