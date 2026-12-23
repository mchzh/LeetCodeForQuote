class Solution {
    // Aggregate subarrray by element
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1); // virtual node as -1

        int n = s.length();
        long rets = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            int j = lastPos[c-'a'];
            rets += (long)(i-j)*(long)(n-i);
            lastPos[c-'a'] = i;
        }
        return rets;
    }
}

// aggregate subarray by element
// not subarray to impact element, it is element to impact how manay subarray
// make the leftmost is active when there is duplicate element
// a | X  X X X a X X a X X X a X X
// -1           j     i           n-1
//   (i-j) * (n-i)
