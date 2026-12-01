import java.util.*;
public class findElement {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n= sc.nextInt();

        int[] arr= new int[n];
        for(int i=0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        System.out.print("Enter data: ");
        int data= sc.nextInt();
        
        int idx= -1;
        for(int i=0; i<arr.length; i++){
            if (arr[i]==data) {
                idx= i;
                break;
            }
        }
        System.out.println("Index no: " +idx);
    }
}