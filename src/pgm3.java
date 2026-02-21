import java.util.Scanner;
public class pgm3{
    public static void main(String[] args){
        int[] arr = new int[5];
        int sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Numbers:");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }
        System.out.println("The sum is : "+sum);


    }
}