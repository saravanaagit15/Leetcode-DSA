class Solution {
    public String replaceDigits(String s) {
        StringBuilder s1 = new StringBuilder();
        String st="abcdefghijklmnopqrstuvwxyz";
        for(int i=0;i<s.length();i++)
        {
            if(!Character.isLetter(s.charAt(i)))
            {
                s1.append(st.charAt(i));
            }
            else
            {
                s1.append(s.charAt(i));
            }
        }
        return s1.toString();

        
    }
}