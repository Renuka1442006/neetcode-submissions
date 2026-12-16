class Solution {
    public boolean isAnagram(String s, String t) {
        
        int n1=s.length();
        int n2=t.length();
        if(n1!=n2)
        {
            return false;
        }
        char[] s1=s.toCharArray();
        char[] s2=t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);
       for(int i=0;i<n1;i++)
       {
          if(s1[i]!=s2[i])
          {
            return false;
          }
       }
       return true;
    }
}
