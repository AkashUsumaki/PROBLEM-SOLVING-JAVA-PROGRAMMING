import java.util.*;
public class WiproProblem8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the limit:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter r:");
        int r = sc.nextInt();
        for(int i=0;i<n;i++){
            arr[i] = i+1;
        }
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
                                                        //ELIMINATE LEFT BINARY AND PRINT REMINING
        for(int i=0;i<n;i++){
            int num = arr[i];
            int[] arr1 = new int[100];
            int dig = 0;
            int c=0;
            while(num>0){
                dig = num%2;
                arr1[c] = dig;
                num/=2;
                c++;
            }
            System.out.print(Arrays.toString(Arrays.copyOfRange(arr1,r,c)));
        }
        sc.close();
    }
}
