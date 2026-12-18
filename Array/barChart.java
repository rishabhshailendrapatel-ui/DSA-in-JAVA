import java.util.Scanner;
public class barChart {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n= sc.nextInt();

        int[] arr= new int[n];
        for(int i=0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }

        int max= arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                max= arr[i];
            }
        }

        for(int flat= max; flat>=1; flat--){
            for(int i=0; i<arr.length; i++){
                if(arr[i]<flat){
                    System.out.print("\t");
                }else{
                    System.out.print("*\t");
                }
            }
            System.out.println();
        }
    }
}

/*
Enter a number: 5
3
6
4
1
5

        *
        *                       *
        *       *               *
*       *       *               *
*       *       *               *
*       *       *       *       *

*/