public class pgm9{
    public static void main(String[] args){
        //Merge the two arrays
        int[] arr1 = {1,2,3,4,5,6};
        int[] arr2 = {7,8,9,10,11};
        int[] resultArray = new int[arr1.length+arr2.length];
        for(int i=0;i<arr1.length;i++){
            resultArray[i]=arr1[i];
        }
        for(int i=0;i<arr2.length;i++){
            resultArray[arr1.length+i]=arr2[i];
        }
        for(int num:resultArray){
            System.out.println(num);
        }
    }
}