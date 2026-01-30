import java.util.*;
public class maxFirst{
    public static void main(String args[]){
        int[] arr={7,1,2,3,4,5,6};
        int[] res=new int[arr.length];
        Arrays.sort(arr);
        int low=0;
        int high=arr.length-1;
        int index=0;
        while(low<=high){
            if(low<=high){
                res[index++]=arr[high--];
            }
            if(low<=high){
                res[index++]=arr[low++];
            }
        }
        System.out.print(Arrays.toString(res));
    }
}