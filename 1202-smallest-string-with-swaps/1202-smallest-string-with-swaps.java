class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int parent[]=new int[n];
        for(int i=0;i<n;i++)
        parent[i]=i;
       for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1), parent);
        }

Map<Integer, List<Integer>> map = new HashMap<>();

for (int i = 0; i < n; i++) {

    int root = find(i, parent);

    map.putIfAbsent(root, new ArrayList<>());

    map.get(root).add(i);
}
char[] result = s.toCharArray();

for (List<Integer> indices : map.values()) {

    List<Character> chars = new ArrayList<>();

    for (int index : indices) {
        chars.add(s.charAt(index));
    }

    Collections.sort(chars);

    Collections.sort(indices);

    for (int i = 0; i < indices.size(); i++) {
        result[indices.get(i)] = chars.get(i);
    }
}
return new String(result);
    }
    int find(int x,int[]parent){
        if(parent[x]==x)return x;
        return parent[x]=find(parent[x],parent);
    }
    void union(int a, int b, int[]parent){
        int pa=find(a,parent);
        int pb=find(b,parent);
        if(pa!=pb)parent[pa]=pb;
    }
}