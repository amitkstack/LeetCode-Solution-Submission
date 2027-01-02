class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;
        for(int i=0; i<s.length(); i++) {
            char str = s.charAt(i);
            if(Character.isDigit(str)) {
                int curr = str - '0';
                if(curr > first) {
                    second = first;
                    first = curr;
                } else if(curr < first && second < curr) second = curr;
            }
        }
        return second;
    }
}
