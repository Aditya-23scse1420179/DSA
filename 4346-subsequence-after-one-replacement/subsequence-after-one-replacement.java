class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i=0,j=0,n=s.length();
        for(int x=0;x<t.length();x++){
            char c=t.charAt(x);
            j=Math.max(j+(j<n&&c==s.charAt(j)?1:0),i+1);
            i+=(i<n&&c==s.charAt(i)?1:0);
        }
        return j>=n;
    }
}