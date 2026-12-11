class Main{
    public static void main(String[] args) {
        int num=13;

        switch(num%2){
            case 0:
                System.out.println("even");
                break;
            default:
                System.out.println("odd");
                break;
        }
    }
}