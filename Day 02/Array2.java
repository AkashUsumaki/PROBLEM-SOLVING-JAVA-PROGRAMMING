import java.util.Scanner;
public class Array2 {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the size of the array");
      int n=sc.nextInt();
      int sum=0;
      int arr[] = new int[n];
      System.out.println("Enter the elements of the array");
      for(int i=0;i<=n-1;i++){
        arr[i] = sc.nextInt();
      }
      for(int i=0;i<=n-1;i++){
         sum+=arr[i];
      }
      System.out.println(sum);
      sc.close();
    }
}
