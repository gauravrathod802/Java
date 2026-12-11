package ArrayDemoNew.Array;

public class MaxValueInArray {
    public static void main(String[] args) {
        int arr[]={13,544,6,89,45};
        int start= 2;
        int end=4;
        System.out.println("Max value in an array is "+ maxVal(arr,start,end));
    }
//    static int maxVal(int arr[]){
//        int max=arr[0];
//
//        for (int i = 1; i < arr.length; i++) {
//            if(arr[i]>max){
//                max=arr[i];
//            }
//        }
//        return max;
//    }
static int maxVal(int arr[], int start, int end){
    int max=arr[start];

    for (int i = start; i <= end; i++) {
        if(arr[i]>max){
            max=arr[i];
        }
    }
    return max;
}
}
