public class pgm16{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,5,4,4,4,3,3};


        for(int i=0;i<arr.length;i++){
            if(arr[i]==-1) continue;
            int count=1;
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    count++;
                    arr[j] = -1;   // mark visited
                }
            }
            System.out.println("The frequency of  "+arr[i] +" is: "+  count);
        }

    }
}
