class Solution {
    public int[] arrayChange(int[] arr, int[][] opr) {
        int n = arr.length;
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) map.put(arr[i] , i);

        for(int[] ele : opr){
            int idx = map.get(ele[0]);
            map.remove(ele[0]);
            arr[idx] = ele[1];
            map.put(arr[idx] , idx);
        }
        return arr;
    }
}