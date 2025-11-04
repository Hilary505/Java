public class Palindrome {
    public static boolean isPalindrome(String s) {
        if (s == null) {
            return null;
        }
        String w = s.toLowerCase();
        int left = 0;
        int right = w.length()-1;
        while(left < right){
            if (w.charAt(left) != w.charAt(right)){
                return false;
            }
        left++;
        right--;
        }
       return true;
    }
}   
