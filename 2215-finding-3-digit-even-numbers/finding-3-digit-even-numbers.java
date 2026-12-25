class Solution {
    public int[] findEvenNumbers(int[] arr) {
        int n = arr.length;
        int[] freq = new int[10];
        for(int i=0; i<n; i++) freq[arr[i]]++;

        List<Integer> list = new ArrayList<>();
        for(int i=1; i<10; i++){
            if(freq[i] == 0) continue;
            freq[i]--;
            for(int j=0; j<10; j++){
                if(freq[j] == 0) continue;
                freq[j]--;
                for(int k=0; k<10; k+=2){
                    if(freq[k] == 0) continue;
                    freq[k]--;
                    int x = i*100 + j*10 + k;
                    list.add(x);
                    freq[k]++;
                }
                freq[j]++;
            }
            freq[i]++;
        }
        int[] ans = new int[list.size()];
        int i = 0;
        for(int ele : list) ans[i++] = ele;
        //Arrays.sort(ans);
        return ans;
    }
}