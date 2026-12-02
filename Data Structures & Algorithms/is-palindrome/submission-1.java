class Solution {
    public boolean isPalindrome(String s) {
        s=s.trim();
        int l=0,r=s.length()-1;
        while(l<r){
            while(l<r && !isalphanum(s.charAt(l))){
                l++;
            }
            while(r>l && !isalphanum(s.charAt(r))){
                r--;
            }
            char left = Character.toLowerCase(s.charAt(l));
            char right = Character.toLowerCase(s.charAt(r));
            if(left!=right){
                return false;
            }
            l++;
            r--;
        } 
        return true;
    }
    public static boolean isalphanum(char ch){
        if('A'<=ch&&ch<='Z'||'a'<=ch&&ch<='z'||'0'<=ch&&ch<='9'){
            return true;
        }
        return false;
    }
}
