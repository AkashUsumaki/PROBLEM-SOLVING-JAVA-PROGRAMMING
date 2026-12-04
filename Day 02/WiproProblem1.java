
public class WiproProblem1 {

    public static void main(String[] args) {

        int[] ar = {10, 20, 20, 10, 10, 30, 50, 10, 20};

        int pairs = 0;
                                                       // 1- FIND NUMBER OF PAIRS
        for (int i = 0; i < ar.length; i++) {

            if (ar[i] != -1) {

                for (int j = i + 1; j < ar.length; j++) {

                    if (ar[i] == ar[j]) {

                        pairs++;

                        ar[i] = -1;
                        ar[j] = -1;

                        break;
                    }
                }
            }
        }

        System.out.println(pairs);
    }
}
