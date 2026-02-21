//shift all the elements to the left by one position  by k times
import java.util.Scanner;
public class pgm11{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter hoe many times you want to rotate the elements : ");
        int n = sc.nextInt();
        int[] arr={1,2,3,4,5,6};
        for(int j=1;j<=n;j++){
            int temp=arr[0];
            for(int i=0;i<arr.length-1;i++){
                arr[i]=arr[i+1];
            }
            arr[arr.length-1]=temp;
        }
        for(int num:arr){
            System.out.print(num);
        }
    }
}