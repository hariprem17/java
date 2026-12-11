import java.util.Scanner;
class Main{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        
        String [][]k=new String[10][3];
        int a=0;
        int b=0;
        int c=0;
        while(true){
         System.out.println("1.Add students");
         System.out.println("2.Search students");
         System.out.println("3.Display Students");
         System.out.println("4.exit");

         int n=sc.nextInt();
        
        switch(n){
            case 1:
                System.out.print("Enter a student name:");
                k[a][0]=sc.next();
                a++;
                System.out.print("enter department:");
                k[b][1]=sc.next();
                b++;
                System.out.print("age:");
                k[c][2]=sc.next();
                c++;
                break;
            
            case 2:
                System.out.println("Enter student name:");
                String name=sc.next();
                for(int i=0;i<10;i++){
                    if(k[i][0] != null && k[i][0].equals(name))
                    {
                        for(int j=0;j<3;j++)
                        {
                            System.out.print(k[i][j]+" ");
                        }
                    }
                }
                System.out.println();
                break;
            
            case 3:
                System.out.println("Student Details:");
                for(int i=0;i<10;i++){
                    
                        if(k[i][0] != null && !k[0][i].isEmpty())
                        {
                           for(int j=0;j<3;j++){
                            System.out.print(k[i][j]+" ");
                           }
                           System.out.println();
                        }
                    
                }
                break;
            case 4:
                System.out.println("exit");
                return;

        }

        }
    }
}