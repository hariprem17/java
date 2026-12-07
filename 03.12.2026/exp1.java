class Main {

    int[] a;
    int size;

    Main(int[] a, int size) {
        this.a = a;
        this.size = size;
    }

    void calculate() {

        int[] b = new int[size];

        int total = 0;
        int k = 0;

        for (int i = 0; i < size; i++) {

            int found = 0;

            for (int j = 0; j < k; j++) {

                if (a[i] == b[j]) {
                    found = 1;
                    break;
                }
            }

            
            if (found == 0) {

                b[k] = a[i];
                k++;

                int count = 0;

                
                for (int j = 0; j < size; j++) {

                    if (a[i] == a[j]) {
                        count++;
                    }
                }

                total = total + count / 2;
            }
        }

        System.out.println("Total pairs: " + total);
    }

    public static void main(String[] args) {

        int[] a = {10, 20, 20, 10, 10, 30, 50, 10, 20};

        int size = a.length;

        Main obj = new Main(a, size);
        obj.calculate();
    }
}