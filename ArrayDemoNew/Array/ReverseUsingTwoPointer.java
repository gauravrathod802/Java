package ArrayDemoNew.Array;

import java.util.Arrays;

public class ReverseUsingTwoPointer {
    public static void main(String[] args) {
        int arr[]={2,3,5,7,3,2};

        Reverse(arr);
        System.out.println(reverse("Gaurav"));
        System.out.println(Arrays.toString(arr));
    }

    static String reverse(String str){
        char ch[]= str.toCharArray();
//        int start=0;
        int end= ch.length-1;

        for (int start = 0; start < end ; start++) {
            SwapChar(ch,start,end);
            end--;
        }
        return new String(ch);
    }

    // worst approach time complexity n^2
//    static String reverse(String str) {
//        String result = "";
//        for (int i = str.length()-1; i >=0 ; i--) {
//            result =  result + str.charAt(i);
//        }
//        return result;
//    }



    static void Reverse(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            Swap(arr,start,end);
            start++;
            end--;
        }
    }
    static void Swap(int[] arr, int start, int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }

    static void SwapChar(char[] arr, int start, int end){
        char temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
}
