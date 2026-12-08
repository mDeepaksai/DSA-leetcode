
class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int left = 0;
        int right = n - 1;

        while (left < right) {

            while (left < right &&
                   !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right &&
                   !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            char ch = Character.toLowerCase(s.charAt(left));
            char ch1 = Character.toLowerCase(s.charAt(right));

            if (ch != ch1) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
