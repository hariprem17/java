import java.util.Scanner;
class Main{
    public static void main(String[]args)
    {
        int r1,r2,c1,c2;
        Scanner sc=new Scanner(System.in);
        r1=sc.nextInt();
        r2=sc.nextInt();
        c1=sc.nextInt();
        c2=sc.nextInt();
        int [][]a=new int[r1][c1];
        int [][]b=new int[r2][c2];

        if(c1==c2 && r1==r2)
        {
        int [][]c=new int[r1][c1];


        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++)
            {
                System.out.println("enter a array1 of "+i+""+j);
                a[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++)
            {
                System.out.println("enter a array1 of "+i+""+j);
                b[i][j]=sc.nextInt();
            }
        }

        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                c[i][j]=a[i][j]+b[i][j];
            }
        }

         for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++)
            {
                System.out.print(c[i][j]+" ");
                
                
            }
            System.out.println();
        }
        }
        else{
            System.out.println("not possible");
        }



    }
}