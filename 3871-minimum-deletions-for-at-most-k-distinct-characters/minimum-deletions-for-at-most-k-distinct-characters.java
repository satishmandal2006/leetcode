class Solution {
    public int minDeletion(String s, int k) {
        int ans[]=new int[26];
        for(int i=0;i<s.length();i++){
            ans[s.charAt(i) - 'a']++;
        }
        Arrays.sort(ans);
        int sum=0;
        for(int i=0;i<ans.length-k;i++){
            sum += ans[i];
        }
        return sum;
    }
}