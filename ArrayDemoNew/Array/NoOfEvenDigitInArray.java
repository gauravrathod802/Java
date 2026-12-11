package ArrayDemoNew.Array;

public class NoOfEvenDigitInArray {
    public static void main(String[] args) {
        int arr[]={4,56,2,5666,3441};
        System.out.println(countOfEven(arr));
    }
    static int countOfEven(int arr[]){
        int count=0;

        for(int num: arr){
            if(even(num)){
                count++;
            }
        }
        return count;
    }
    static boolean even(int num){
        int noOfDigit= countDigit(num);
        if(noOfDigit%2==0){
            return true;
        }
        return false;
    }
    static int countDigit(int num){
        int count=0;
        while(num>0){
            count++;
            num=num/10;
        }
        return count;
    }
}
