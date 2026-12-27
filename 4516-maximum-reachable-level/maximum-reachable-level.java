class Solution {
    public int maxLevel(int x, int fr, int sr, int t) {
        while(x<70&&t>=fr){
            t-=fr;
            x+=1;
            
        };
        while(t>=sr&&x<100){
            t-=sr;
            x+=1;
            
        };
        return x;
    }
}