package ArrayDemoNew.Searching;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = {2,3,5,6,7,8,9,12,56,355};
        int target = 9;

        int ans=search(arr,target);
        System.out.println(ans);

    }
    static int search(int arr[], int target){
        int start = 0;
        int end =arr.length-1;

        while(start <= end){
            int mid= start + (end-start)/2;

            // 12 > 8
            if(arr[mid] > target){
                end=mid-1;
            }else if(arr[mid] < target){
                start=mid+1;
            }else{
                return mid;
            }

        }
        return -1;
    }
}
