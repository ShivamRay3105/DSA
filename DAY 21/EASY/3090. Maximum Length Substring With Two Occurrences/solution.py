class Solution:
    def maximumLengthSubstring(self, s: str) -> int:
        maxLen = 0
        freq = {}
        left = 0

        for right in range(len(s)):

            freq[s[right]] = 1 + freq.get(s[right], 0)

            while freq[s[right]] > 2:
                freq[s[left]] -= 1
                left += 1
                
            maxLen = max(maxLen, right - left + 1)

        return maxLen