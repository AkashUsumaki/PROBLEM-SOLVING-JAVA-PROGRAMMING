import java.util.Scanner;
public class WiproProblem10 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n:");
    int n = sc.nextInt();
    int[][] arr = new int[n][2];
    System.out.println("Enter the elements in array:");
    for(int i=0;i<=n-1;i++){
        for(int j=0;j<2;j++){
            arr[i][j] = sc.nextInt();
        }
    }
                                                        //MOMENTUM = VELOCITY*MASS
    int sum =0;                                         //SUM OF MOMENTUM
    for(int i=0;i<=n-1;i++){
        int mul = 1;
        for(int j=0;j<2;j++){
            mul *= arr[i][j];    
        }
         sum += mul; 
    }

    System.out.println("The total Momentum:" + sum);




sc.close();    
    }
}
