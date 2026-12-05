class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        int i = 0;
        int j = 0;
        int n = s1.length();
        int m = s2.length();
        List<List<String>> ans = new ArrayList<>();
        int c = 0;
        int k = 0;
        while(i<n && j<m){
            if(s1.charAt(i)!=s2.charAt(j)){
                int l = i;
                while(i<n && j<m && s1.charAt(i)!=s2.charAt(j)){
                    i++;
                    j++;
                }
                ans.add(new ArrayList<>());
                ans.get(k).add(s1.substring(l,j));
                ans.get(k).add(s2.substring(l,j));
                k++;
                i++;
                j++;
            }
            else{
                i++;
                j++;
            }
        }
        return ans;
    }
}