class Solution {
    int par[];
    int rank[];
    public int find(int n){
        if(n==par[n]) return n;
        else return par[n] = find(par[n]);
    }
    public void union(int a,int b){
        int PA = find(a);
        int PB = find(b);
        if(rank[a]==rank[b]){
            par[PA] = PB;
            rank[b]++;
        }
        else if(rank[a]>rank[b]) par[PB] = PA;
        else par[PA] = PB;
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        par = new int[n];
        rank = new int[n];
        for(int i = 0;i<n;i++) par[i] = i;
        for(List<Integer> p : pairs) union(p.get(0),p.get(1));
        Map<Integer,List<Integer>> map = new HashMap<>();
        for(int i = 0;i<n;i++){
            int root = find(i);
            map.putIfAbsent(root,new ArrayList<>());
            map.get(root).add(i);
        }
        char[] ans = s.toCharArray();
        for(List<Integer> ele : map.values()){
            List<Character> chars = new ArrayList<>();
            for(int key : ele) chars.add(s.charAt(key));
            Collections.sort(ele);
            Collections.sort(chars);
            for(int i = 0;i<ele.size();i++) ans[ele.get(i)] = chars.get(i);
        }
        return new String(ans);
    }
}