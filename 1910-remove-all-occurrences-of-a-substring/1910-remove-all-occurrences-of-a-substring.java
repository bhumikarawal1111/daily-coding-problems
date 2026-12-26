class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder sb = new StringBuilder(s);
        int m = part.length();

        while(true){
           int si = sb.indexOf(part);
           if(si == -1){
            break;
           }
           int ei = si+m; 
           sb.delete(si,ei);
        }
        return sb.toString();
        
    }
}