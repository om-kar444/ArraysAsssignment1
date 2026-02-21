public class pgm17 {
    public static void main(String[] args) {
        //Check if an array contains the duplicate elements
        int[] arr={1,2,3,4,5,6,8,7};
        boolean isDuplicate=false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length-1;j++){
                if(arr[i]==arr[j]){
                 isDuplicate=true;
                 break;
                }
            }

        }
        if(isDuplicate){
            System.out.println("Duplicate found ");
        }else{
            System.out.println("Duplicate element not  found");
        }
    }
}
