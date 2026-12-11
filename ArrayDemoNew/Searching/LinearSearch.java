package ArrayDemoNew.Searching;

public class LinearSearch {
    public static void main(String[] args) {
        int arr[]={2,3,5,6,8,10};

        System.out.println(Search(arr,1));

    }
    static int Search(int arr[], int target){
        // adding edge case if the array is empty
        if(arr==null){
            return -1;
        }

        for (int index = 0; index < arr.length; index++) {
            if(arr[index]==target){
                return index;
            }
        }
        return -1;
    }
}
