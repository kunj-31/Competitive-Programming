class Solution {
    public int totalFruit(int[] fruits) {
        int low=0;
        int res=-1;
        int k=2;

        Map<Integer,Integer> f=new HashMap<>();

        for(int high=0;high<fruits.length;high++){
            int c= fruits[high];
            f.put(c,f.getOrDefault(c,0)+1);

            while (f.size() > 2) {

                f.put(fruits[low], f.get(fruits[low]) - 1);

                if (f.get(fruits[low]) == 0) {
                    f.remove(fruits[low]);
                }

                low++;
            }

            int len=high-low+1;
            res=Math.max(res,len);
        }
        return res;
    }

}