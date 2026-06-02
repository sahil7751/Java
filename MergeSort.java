public class MergeSort {
    public static void merge(int arr[] , int si , int mid , int ei ){
        
    }

    public static void divide(int arr[], int si, int ei){ // si = starting index , ei = ending index
        if (si >= ei){
            return;
        }
        
        int mid = (si + ei)/2;
        divide(arr, si, mid);
        divide(arr, mid+1, ei);
        merge(arr, si, mid, ei);
    }
    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8};
        int n = arr.length;
    }
}