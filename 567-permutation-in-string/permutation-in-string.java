class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()){
            return false ;
        }

        int low =0;
        int high = s1.length() -1;

        while(high < s2.length()){
            String substr = s2.substring(low , high+1);

            if(checkPermutation(s1 , substr)){
                return true;
            }
            low++;
            high++;
        }
        return false ;
    }

    public boolean checkPermutation(String s1 , String ss2){
        char[] sa1 = s1.toCharArray();
        char[] sa2 = ss2.toCharArray();
        
        Arrays.sort(sa1);
        Arrays.sort(sa2);

        return Arrays.equals(sa1 , sa2);
    }
}