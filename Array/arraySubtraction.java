import java.util.Scanner;
public class arraySubtraction {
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

        int[] diff= new int[n1];
        int d;
        int carry=0;
        int i= arr1.length-1;
        int j= arr2.length-1;
        int k= diff.length-1;
        while (k>=0) {
            int arr2v= j>=0?arr2[j]:0;
            if (arr1[i]+carry>=arr2v) {
                d= arr1[i]+carry-arr2v;
                carry=0;
            }
            else{
                d= arr1[i]+carry+10-arr2v;
                carry=-1;
            }

            diff[k]= d;
            i--;
            j--;
            k--;
        }
        
        int idx=0;
        while (idx < diff.length) {
            if(diff[idx]==0){
                idx++;
            }else{
                break;
            }
        }
        while (idx < diff.length) {
            System.out.print(diff[idx]);
            idx++;
        }
    }
}

/* 
Enter a number N1: 3
5
5
5
Enter a number N2: 3
2
2
2
333
*/