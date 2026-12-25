import java.util.*;

class Main{

    static int count = 1;

    Main(int a){
        if(count<=3 & a==1 ){
            
            System.out.println(count);
            count++;
            

        }
        else if(count>3 || a!=1){
            System.out.println("Released");
            count=count-1;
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