class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                boolean left  = i > 0 && hamsters.charAt(i - 1) == '.';
                boolean right = i < n - 1 && hamsters.charAt(i + 1) == '.';
                if (!left && !right) return -1;
            }
        }
        int count = 0, lastBucket = -2;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H') continue;
            if (lastBucket == i - 1) continue;
            if (i + 1 < n && hamsters.charAt(i + 1)=='.'){
                lastBucket = i + 1;
            }
            else{
                lastBucket = i - 1;
            }
            count++;
        }
        return count;
    }
}