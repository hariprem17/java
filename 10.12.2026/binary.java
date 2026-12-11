class Main{
    public static void main(String[] args) {
        int decimal=8;
        int binary=0;
        int place=1;

        while(decimal>0){
            decimal=decimal%2;
            binary=binary+(decimal*place);
            place=place*10;
            decimal=decimal/2;
        }
    }
}