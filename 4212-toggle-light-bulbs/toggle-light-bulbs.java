class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int num = bulbs.get(i);

            arr[num] = !arr[num];
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(arr[i] == true){
                ans.add(i);
            }
        }
        return ans;
    }
}