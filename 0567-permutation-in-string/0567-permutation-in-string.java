class Solution {
    public boolean isFreqSame(int freq[], int winFreq[]){
        for(int i=0; i<26; i++ ){
            if(freq[i] != winFreq[i]){
                return false;
            }
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        int freq[] = new int[26];
        for(int i=0; i<s1.length(); i++){
            freq[s1.charAt(i) -'a']++;
        }
        int windowSize = s1.length();

        for(int i=0; i<s2.length(); i++){
            int winIdx = 0, idx =i;
            int winFreq[] = new int[26];

            while(winIdx < windowSize && idx < s2.length()){
                winFreq[s2.charAt(idx) - 'a']++;

                winIdx++; idx++;
            }

            if(isFreqSame(freq, winFreq)){
                return true;
            }
        }
        return false;
    }
}