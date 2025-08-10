import java.util.Arrays;

class Solution {
    public boolean reorderedPowerOf2(int n) {
        char[] arr = String.valueOf(n).toCharArray();
        Arrays.sort(arr);
        int p =1;
        while(p<= 1e9){
            char[] cur = String.valueOf(p).toCharArray();
            Arrays.sort(cur);
            if(Arrays.equals(arr,cur)){return true;}
            p *=2;
        }

        return false;
    }
}