package DSA.Arrays;

public class Binary_Sort {
    public static void main(String[] args) {
//        int[] arr= {1,3,5,6,13,53,64,75};
        int[] arr= {-1,0,3,5,9,12};
//        int element = 5;
        int element = 2;
        System.out.println(findIndexOfElement(arr,element));
    }

    private static int findIndexOfElement(int[] arr, int element) {
        int low = 0;
        int high = arr.length-1;
        while (low<=high){
            int mid = low+ (high -low)/2;
            if (element == arr[mid])
                return mid;
            if (element > arr[mid]) {
                low = mid+1;
            } else {
                high = mid-1;
            }
        }
        return -1;
    }
}
