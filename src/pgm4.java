public class pgm4{
    //Find the First largest and the second largest element in an arrays
    public static  void main(String[] args){
        int[] arr={8,2,3,4,5,6,7};
        int max=0;
        int secondMax=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[max]){
                max=i;
            }
        }
        System.out.println("The maximum element in athe arrya is :"+arr[max]);
        arr[max]=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[secondMax]){
                arr[secondMax]=arr[i];
            }

        }
        System.out.println("The Second maximum element in athe arrya is :"+arr[secondMax]);



    }
}