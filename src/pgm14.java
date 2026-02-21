//check if any duplicate elements and remove it
public class pgm14{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,7,8,2,5,6,2,10};
        for(int i = 0; i < arr.length - 1; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println("The element " + arr[i] + " is duplicated");
                    arr[j] = -1;  // mark duplicate (assuming no negative numbers)
                }
            }
        }
        for(int num:arr){
            System.out.println(num);
        }
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=-1){
                arr[index]=arr[i];
                index++;
            }
        }
        System.out.println("After removing duplicates:");

        for(int i = 0; i < index; i++){
            System.out.println(arr[i]);
        }
    }
}