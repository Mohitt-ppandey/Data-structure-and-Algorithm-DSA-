class Solution {
    public String reverseVowels(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        int i = 0 , j = n-1;
        while(i<=j){
            char c1 = Character.toLowerCase(s.charAt(i));
            char c2 = Character.toLowerCase(s.charAt(j));
            if(c1 != 'a' && c1 != 'e' && c1 != 'i' && c1 != 'o' && c1 != 'u') i++;    
            if(c2 != 'a' && c2 != 'e' && c2 != 'i' && c2 != 'o' && c2 != 'u') j--; 
            if((c1 == 'a' || c1 == 'e' || c1 == 'i' || c1 == 'o' || c1 == 'u') && (c2 == 'a' || c2 == 'e' || c2 == 'i' || c2 == 'o' || c2 == 'u')) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }

        }
        return new String(arr);
    }
}