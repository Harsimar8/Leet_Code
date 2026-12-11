class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int pair = 0;
        if (("H" + hamsters + "H").contains("HHH")){
            return -1;
        }
        count = n - (hamsters.replace("H","").length());
        pair = (n - (hamsters.replace("H.H","").length())) / 3;
        return count - pair;
    }
}