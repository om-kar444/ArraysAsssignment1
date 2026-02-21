public class pgm15{
    public static void main(String[] args ){
        //Shift all the 0s to the last without changing the order
        int[] arr= {1,2,3,4,5,0,6,1,0,5,0,0,2,0,2,0};
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count++;
            }
        }

        System.out.println("The number of the 0s are :"+count);

        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[index]=arr[i];
                index++;
            }
        }

        for(int i = index; i < arr.length; i++){
            arr[i] = 0;
        }

        for(int num : arr){
            System.out.println(num);
        }
    }
}