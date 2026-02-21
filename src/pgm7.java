//Check wheather the two arrays are equal or no

public class pgm7{
    public static void main(String[] args){

        int[] arr1 = {1,2,3,4,5,6,7,8,7};
        int[] arr2 = {1,2,3,4,5,6,7,8,7};
        boolean isEqual=true;
        if(arr1.length==arr2.length){
            for(int i=0;i<arr1.length;i++){
                if(arr1[i]!=arr2[i]){
                    isEqual=false;
                }
            }
        }
        else{
            isEqual=false;
        }
        if(isEqual){
            System.out.println("Both the arrays are Equal");
        }else{
            System.out.println("Both the arrays are not equal ");
        }
    }
}
