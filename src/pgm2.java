import java.util.Scanner;
public class pgm2{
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
        System.out.println("Printing the Array in the reverse order:");
        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}