import java.util.Scanner;
public class WiproProblem3 {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of an array:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
        System.out.println(arr[i]);
        }                                   //SHIFT NUMBER IN ARRAY BASED ON R
        System.out.println("Enter r:");
        int r = sc.nextInt();
        int temp=0;
        for(int i=0;i<r;i++){
             temp = arr[0];
            for(int j=1;j<n;j++){
            arr[j-1] = arr[j];   
            }
           arr[n-1] = temp; 
        }
System.out.println("After Shifting:");
for(int i=0;i<n;i++){
    System.out.println(arr[i]);
}
        sc.close();
     }
}
