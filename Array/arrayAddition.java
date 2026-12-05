import java.util.Scanner;
public class arrayAddition {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter a number N1: ");
        int n1= sc.nextInt();
        int[] arr1= new int[n1];
        for(int i=0; i<arr1.length; i++){
            arr1[i]= sc.nextInt();
        }

        System.out.print("Enter a number N2: ");
        int n2= sc.nextInt();
        int[] arr2= new int[n2];
        for(int i=0; i<arr2.length; i++){
            arr2[i]= sc.nextInt();
        }

        int[] sum= new int[n1>n2? n1:n2];
        int carry=0;
        int i= arr1.length-1;
        int j= arr2.length-1;
        int k= sum.length-1;
        while (k>=0) {
            int d=carry;
            if(i>=0){
                d+=arr1[i];
            }
            if(j>=0){
                d+=arr2[j];
            }
            d= d%10;
            carry= d/10;
            sum[k]=d;
            i--;
            j--;
            k--;
        }

        if(carry!=0){
            System.out.print(carry);
        }
        for(int val:sum){
            System.out.print(val);
        }
    }
}


/*
Enter a number N1: 3
2
5
5
Enter a number N2: 3
3
2
2

Ans: 577
*/