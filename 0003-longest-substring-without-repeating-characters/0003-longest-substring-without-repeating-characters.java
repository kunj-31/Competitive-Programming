class Solution {
    public int lengthOfLongestSubstring(String s) {
        int low=0;
        int res=0;
        int n=s.length();
        Map<Character,Integer> f= new HashMap<>();

        for(int high=0;high<n;high++){
            char c=s.charAt(high);
            f.put(c,f.getOrDefault(c,0)+1);

            
            while (f.get(c) > 1) {

                char ch = s.charAt(low);

                f.put(ch, f.get(ch) - 1);

                low++;
            }


            int length=high-low+1;
            res=Math.max(res,length);
        }

        return res;
    }
}