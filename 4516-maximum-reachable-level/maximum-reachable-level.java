class Solution {
    public int maxLevel(int x, int fr, int sr, int t) {
        if(x<70&&t>=fr){
            do{
                t-=fr;
                x+=1;
            }while(x<70&&t>=fr);
        }
        if(t>=sr&&x<100){
            do{
                t-=sr;
                x+=1;
                
            }while(t>=sr&&x<100);
        }
        return x;
    }
}