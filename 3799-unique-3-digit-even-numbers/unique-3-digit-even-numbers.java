class Solution {
    public int totalNumbers(int[] arr) {
        int[] freq = new int[10];
        int ans = 0;
        for(int ele : arr) freq[ele]++; 
         for(int i=1; i<10; i++){
            if(freq[i] == 0) continue;
            freq[i]--;
            for(int j=0; j<10; j++){
                if(freq[j] == 0) continue;
                freq[j]--;
                for(int k=0; k<10; k+=2){
                    if(freq[k] == 0) continue;
                    freq[k]--;
                    ans++;
                    freq[k]++;
                }
                freq[j]++;
            }
            freq[i]++;
        }
        return ans;
    }
}