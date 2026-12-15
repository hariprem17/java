class Main{
    public static void main(String[] args) {
        int n=5;
        int k=2*n-1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=k;j++){
                if(j>i && j<=k-i){
                    System.out.print("  ");
                }
                else{
                    System.out.print("* ");
                }
                
            }
            System.out.println();
        }
    }
}