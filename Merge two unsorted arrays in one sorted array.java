import java.util.Scanner;
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        System.out.println("enter the limit of first array");
        Scanner scan = new Scanner(System.in);
        int m = scan.nextInt();
        int arr[] = new int[m];
        System.out.println("enter the elements of first array");
        for(int i=0;i < m;i++){
           arr[i] = scan.nextInt(); 
        }
        System.out.println("enter the limit of second array");
        int n = scan.nextInt();
        int brr[] = new int[n];
        System.out.println("enter the elements of second array");
        for(int i=0;i < n;i++){
           brr[i] = scan.nextInt(); 
        }
       int crr[] =new int[m+n];
       for(int i=0;i < m;i++){
           crr[i] = arr[i];
       }
            int k=m;
       for(int i=0;i < n;i++){
           crr[k] = brr[i];
           k++;
       }
       System.out.println("display all the elements in sorted order");
       Arrays.sort(crr);
       for(int i=0;i<m+n;i++){
          System.out.println(crr[i]);
       }
    }
}