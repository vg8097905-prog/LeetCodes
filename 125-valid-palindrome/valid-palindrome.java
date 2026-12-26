class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {

            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;// skip punctuation/space on the left
            }
            else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;// skip punctuation/space on the right
            } else {
                // Both are valid letters/digits!
                // 1\. Check if their lowercase versions do NOT match:
                if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}