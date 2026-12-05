class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        ArrayList<Integer> result = new ArrayList<>();

        int n = nums1.length;
        int m = nums2.length;
        int[] small = (n <= m) ? nums1 : nums2;
        int[] large = (n <= m) ? nums2 : nums1;
        boolean[] visited = new boolean[large.length];
        for (int i = 0; i < small.length; i++) {
            for (int j = 0; j < large.length; j++) {
                if (!visited[j] && small[i] == large[j]) {

                    result.add(small[i]);
                    visited[j] = true;
                    break;
                }
            }
        }
        int[] ans = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }
}
