//Create an array and replace all negative numbers with 0
public class pgm8{
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,-1,-3,3,-4,-5};
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                arr[i]=0;
            }
        }
        for(int num : arr){
            System.out.println(num);
        }
    }
}
