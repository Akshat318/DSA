class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String sb = "";
        for(String word : words)
        {
            sb = sb + word;
            if(sb.equals(s))
            {
                return true;
            }
            if(sb.length()>= s.length())
            {
                return false;
            }
        }
        return false;
    }
}