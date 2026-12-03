class Solution {
    public boolean isAnagram(String s, String t) {

        
        // char[] chars = s.toCharArray();
        // char[] chars1 = t.toCharArray();
        
        // Arrays.sort(chars);
        // Arrays.sort(chars1);
        
        // return Arrays.equals(chars, chars1);




        // 1. If lengths differ, impossible to be anagrams
        if (s.length() != t.length()) {
            return false;
        }

        // 2. Our Scrabble tally sheet: Letter -> Count
        Map<Character, Integer> countMap = new HashMap<>();

        // 3. Tally up all characters from 's'
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }

        // 4. Subtract counts using characters from 't'
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);

            // If the letter was never in 's', or we used it too many times:
            if (!countMap.containsKey(c) || countMap.get(c) == 0) {
                return false;
            }

            // Decrement the tally
            countMap.put(c, countMap.get(c) - 1);
        }
        return true;
    }
}
    
