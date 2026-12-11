import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        int n=sc.nextInt();
        float balance=5000;

        switch(n){
            case 1:
                System.out.println("Balance:"+balance);
                break;
                
            case 2:
                System.out.println("deposit a amount");
                int amount=sc.nextInt();
                balance+=amount;
                System.out.println(balance);
                break;
            
            case 3:
                System.out.println("enter withdraw amount:");
                int wamount=sc.nextInt();
                balance-=wamount;
                System.out.println(balance);
                break;
            
            case 4:
                System.out.println("Thankyou");
                break;
            
            default:
                System.out.println("Invalid choise");
                break;

        }
    }
}