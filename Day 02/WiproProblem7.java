import java.util.Scanner;
public class WiproProblem7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int count=0;
    for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
    }

    for(int i=0;i<n;i++){
        System.out.print(arr[i]+" ");             // TOTAL SWITCHES IN MARK BEST GRADES
    }
    int min =arr[0];
    for(int i=1;i<n;i++){
        if(arr[i]<min){
            min = arr[i];
            count++;
        }
    }
    System.out.println("Total Switches: "+count);
        sc.close();
    }
}
