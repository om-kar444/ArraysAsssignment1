public class pgm5{
    //Fine the First and the seecond smallest elemet in ana array
    public static  void main(String[] args){
        int[] arr={1,2,3,4,5,6,7};
        int min=0;
        int secondMin=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[min]){
                min=i;
            }
        }
        System.out.println("The minimum element in athe arrya is :"+arr[min]);
        arr[min]=Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[secondMin]){
                arr[secondMin]=arr[i];
            }

        }
        System.out.println("The Second minimum element in athe arrya is :"+arr[secondMin]);



    }
}