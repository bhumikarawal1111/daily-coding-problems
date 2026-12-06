class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n = arr.length;
        HashMap<Integer, Integer> m = new HashMap<>();
        HashSet<Integer> s = new HashSet<>();

        for(int i=0; i<n ; i++){
            m.put(arr[i], m.getOrDefault(arr[i], 0)+1);
        }
        for(int i=0; i<n; i++){
            s.add(m.get(arr[i]));
        }
        return m.size()==s.size();
        
        
    }
}