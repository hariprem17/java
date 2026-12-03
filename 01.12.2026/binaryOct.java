import java.util.Scanner;

class Addition{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter First bin num:");
        int num1=sc.nextInt();
        System.out.println("enter second bin num:");
        int num2=sc.nextInt();
        int carry=0;
        int digit=0;
        int place=1;
        int result=0;
        
        

        while(num1>0||num2>0||carry>0)
        {

        int bit1=num1%10;
        int bit2=num2%10;
        int sum=bit1+bit2+carry;

        digit=sum%2;
        carry=sum/2;

        result=result+(digit*place);
        place=place*10;
        
        num1=num1/10;
        num2=num2/10;
    }
    System.out.println(result);
 
   
   int dec=result;
   int octal=0;
   int add=1;


   while(dec>0){

    int num=dec%10;

    if(num==1){
        octal=octal+add;
    }

    add=add*2;
    dec=dec/10;

   }
   System.out.println(octal);
   
   int deci=octal;
   int oct=0;
   int place1=1;

   while(deci>0){
    int num=deci%8;
    oct=oct+(num*place1);
    place1=place1*10;
    deci=deci/8;
   }
   System.out.println(oct);
    }
}