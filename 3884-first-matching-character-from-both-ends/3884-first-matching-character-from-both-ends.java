class Solution {
    public int firstMatchingIndex(String s) {
        int right=s.length()-1;
        int left=0;       
        while(left<=right){
            if(s.charAt(left)==s.charAt(right))return left;
            else{
                left++;
                right--;
            }
        }
        return -1;
    }
}