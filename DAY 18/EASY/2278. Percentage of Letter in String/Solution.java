class Solution {
    public int percentageLetter(String s, char letter) {
        int charCounter = 0;
        for (char c : s.toCharArray()) {
            if (letter == c)
                charCounter++;
        }
        return (charCounter * 100) / s.length();
    }
}