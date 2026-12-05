class Solution:
    def decryptMessage(self, s: str) -> str:
        res = []
        for token in s.split():
            word,key_str = token.split('#')
            key = int(key_str)%26
            de_word = "".join(chr((ord(c)-ord('a')-key)%26 + ord('a'))for c in word)
            res.append(de_word)
        return " ".join(res)        
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna