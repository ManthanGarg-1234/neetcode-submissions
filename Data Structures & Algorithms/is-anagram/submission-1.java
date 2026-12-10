class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        char[] chS = s.toCharArray();
        char[] chT = t.toCharArray();
        Arrays.sort(chS);
        Arrays.sort(chT);
        s = new String(chS);
        t = new String(chT);
        int i = 0;
        int j = 0;
        while(i < s.length() && j < s.length()){
            if(s.charAt(i) != t.charAt(i)) return false;
            i++;
            j++;
        }
        return true;
    }
}
