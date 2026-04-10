class Solution {
    public boolean isAnagram(String s, String t) {
        char[] charsS = s.toCharArray();
        char[] charsT = t.toCharArray();
        Arrays.sort(charsS);
        Arrays.sort(charsT);
        boolean b = false;
        if (charsS.length != charsT.length) {
            b = false;
        }
        else if (Arrays.equals(charsS, charsT)) {
            b= true;
        }
        return b;
    }
}

