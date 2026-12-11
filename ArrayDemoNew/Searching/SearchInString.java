package ArrayDemoNew.Searching;

public class SearchInString {
    public static void main(String[] args) {
        String name="Gaurav";
        char ch='g';

        System.out.println(Search(name, ch));
    }
    static boolean Search(String name, char target){
//        char character[]=name.toCharArray();
//
//        for (int i = 0; i < character.length; i++) {
//            if(character[i]==target){
//                return true;
//            }
//        }

        for (int i = 0; i < name.length(); i++) {
            if(Character.toLowerCase(target) == Character.toLowerCase(name.charAt(i))){
                return true;
            }
        }

        return false;
    }

}
