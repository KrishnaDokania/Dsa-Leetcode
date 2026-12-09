class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
     int m=s.length();   
     int n=sub.length();
     Map<Character,Set<Character>>map=new HashMap<>();
     for(int i=0;i<mappings.length;i++){
        map.computeIfAbsent(mappings[i][0],k -> new HashSet<>()).add(mappings[i][1]);
     }
     for(int i=0;i<=m-n;i++){
        boolean found=true;
        for(int j=0;j<n;j++){
            char c1=s.charAt(i+j);
            char c2=sub.charAt(j);
            if(c1==c2)continue;
            else if(map.containsKey(c2)&&map.get(c2).contains(c1))continue;
            else{ found=false;
            break;
            }
        }
        if(found==true)return true;
     }   
     return false;
    }
}