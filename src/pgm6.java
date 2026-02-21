public class pgm6 {
    public static void main(String[] args) {
        //Compy the elements from one array to the another array
       int[] arr1 = {1,2,3,4,5,6,7,8,9};
       int[] arr2 = new int[arr1.length];
       for(int i=0;i<arr1.length;i++){
           arr2[i]=arr1[i];
       }
       for(int num:arr2){
           System.out.println(num);
       }



    }
}
