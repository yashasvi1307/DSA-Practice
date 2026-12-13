class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        
        // Iterate only through odd indices where digits are located
        for (int i = 1; i < chars.length; i += 2) {
            // Convert digit char to integer value (chars[i] - '0') 
            // and add it to the previous character's ASCII value
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        
        return String.valueOf(chars);
    }
}
