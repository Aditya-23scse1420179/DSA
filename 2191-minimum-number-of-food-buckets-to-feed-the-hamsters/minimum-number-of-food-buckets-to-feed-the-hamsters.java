class Solution {
    public int minimumBuckets(String h) {
        char[]arr=h.toCharArray();
        int count=0;
        for(int i=0;i<h.length();i++){
            if(arr[i]=='H'){
                if(i>0&&arr[i-1]=='B')continue;//allready feed
                if(i+1<h.length()&&arr[i+1]=='.'){//right me . to feed
                    arr[i+1]='B';
                    count++;
                }else if(i>0&&arr[i-1]=='.'){//right me kuch nhi to left me feed
                    arr[i-1]='B';
                    count++;
                }else return -1;//invalid case
            }
        }
        return count;
        
    }
}