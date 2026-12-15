class Main{
    public static void main(String[] args) {
        String a="6A3";
        int k=0;
        int sum=0;


        for(int i=a.length()-1;i>=0;i--){
           char n=a.charAt(i);
           int rem=1;
           int result=1;

           if(n>='0' && n<='9'){
            rem=n-'0';
           }
           else if(n>='A' && n<='Z'){
            rem=n-'A'+10;
           }

           for(int j=0;j<k;j++){
               result=result*16;
           }
           k++;
           int calculate=rem*result;
           sum=sum+calculate;
        }
        System.out.println(sum);
    }
}