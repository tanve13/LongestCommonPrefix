class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs == null || strs.length == 0 ) return "";
        String first = strs[0];
        for(int i=1;i<strs.length;i++){
            while (strs[i].indexOf(first) != 0) {
                first = first.substring(0, first.length() - 1);
                if (first.isEmpty()) return "";
            }
        }
        return first;
    }
}
public class Main{
    public static void main(String[] args) {
        String strs[] = {"flower","flow","flowchart","flight"};
        Solution sol = new Solution();
        System.out.println("Longest Common Prefix are:" +sol.longestCommonPrefix(strs));
    }
}