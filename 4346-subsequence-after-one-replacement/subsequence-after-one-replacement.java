class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n>m) return false;
        int[] pref=new int[n+1];
        pref[0]=0;
        for(int i=0;i<n;i++){
            int p=pref[i];
            while(p<m&&t.charAt(p)!=s.charAt(i)){
                p++;
            }
            if(p==m){
                pref[i+1]=m+1;
            }
            else{
                pref[i+1]=p+1;
            }
        }
        if(pref[n]<=m) return true;
        String melvoritha=s+"#"+t;
        int[] suff=new int[n+1];
        suff[n]=m-1;
        int p=m-1;
        for(int i=n-1;i>=0;i--){
            while(p>=0 &&t.charAt(p)!=s.charAt(i)){
                p--;
            }
            if(p<0){
                suff[i] =-2;
            }
            else{
                suff[i]=p-1;
                p--;
            }
        }
        for(int i=0;i<n;i++){
            if(pref[i]==m+1) continue;
            if(i+1<n && suff[i+1]==-2) continue;
            int left=pref[i];
            int right=(i==n-1) ? (m-1) : suff[i+1];
            if(left<=right){
                return true;
            }
        }
        return false;
    }
}