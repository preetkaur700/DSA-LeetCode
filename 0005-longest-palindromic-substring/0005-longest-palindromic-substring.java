class Solution {
    public String longestPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
       int n = s.length();
       int max=0;
       int start=0;
       for(int i=0;i<n;i++){
        for(int j=i;j<n;j++){
            if(palindrome(s,i,j)==true){
                int len = j-i+1;
                if(len>max){
                    max=len;
                    start=i;
                }
            }
        }
    }

       for(int i=start;i<start+max;i++){
         sb.append(s.charAt(i));
       }
       return sb.toString();
}

    public boolean palindrome(String s,int l,int r){
       
        
        while(l<r){
           if(s.charAt(l)!=s.charAt(r))return false;
           l++;
           r--;
        }
        return true;
    }
}