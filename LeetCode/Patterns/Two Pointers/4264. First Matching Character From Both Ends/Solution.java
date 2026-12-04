class Solution {
    public int firstMatchingIndex(String s) {
        int s1=-1;
        int n=s.length();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==s.charAt(n-i-1))
            {
                s1=i;
                break;
            }
            
        }
        return s1;

    }
}