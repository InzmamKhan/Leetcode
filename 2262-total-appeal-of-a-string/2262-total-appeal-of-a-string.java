class Solution {
    public long appealSum(String s) {
        long totalAppeal = 0;
        long currentSum = 0;
        int[] lastSeen = new int[26];
        java.util.Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            currentSum += i - lastSeen[c];
            totalAppeal += currentSum;
            lastSeen[c] = i;
        }

        return totalAppeal;
    }
}