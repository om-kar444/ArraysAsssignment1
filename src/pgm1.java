import java.util.Scanner;
public class pgm1{
    //Create an array of size 5 , print all the numbers
    public static void main(String[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Numbers:");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("The Arrays in the Correct Order is : ");
        for(int num : arr){
            System.out.println(num);
        }
    }
}