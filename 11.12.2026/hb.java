class Main{
    public static void main(String[] args) {
        int a=0x6A3;
        int k=0;
        int mul=1;
        int dec=0;
        while(a>0)
        {
            int rem=a%10;
            for(int i=0;i<k;i++){
                mul=mul*16;
            }
            k++;
            a=a/10;
            int result=rem*mul;
            dec=dec+result;
        }
        System.out.println(dec);
    }
}