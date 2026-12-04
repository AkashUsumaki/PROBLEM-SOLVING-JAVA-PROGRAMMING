import java.util.Scanner;
public class WiproProblem9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n and k:");
        int[][] arr = new int[1][2];
        for(int i=0;i<1;i++){
            for(int j=0;j<2;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        int n = arr[0][0];
        int k = arr[0][1];                      //IN THE LIMIT COUNT THE NO OF NUMBERS WHICH HAS REQ 1'S
        int rem;
        int count2 = 0;
        for(int i=1;i<n;i++){
            int num=i;
            int count1 = 0;
            while(num>0){
                 
                rem=num%2;
            if(rem==1){
                count1++;
            }
            num=num/2;
                }
            if(count1==k){
                count2++;
            }
        }

        System.out.println("The answer is:" + count2);
        sc.close();
    }
}
