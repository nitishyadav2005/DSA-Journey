class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans = new ArrayList<>();
        Collections.sort(bulbs);
        for(int i=0; i<bulbs.size(); i++){
            if(ans.size()==0){
                ans.add(bulbs.get(i));
            }
            else if(bulbs.get(i).equals(bulbs.get(i-1))) {
                if(ans.get(ans.size()-1).equals(bulbs.get(i))) {
                    ans.remove(ans.size()-1);
                } else {
                    ans.add(bulbs.get(i));
                }
            } else{
                ans.add(bulbs.get(i));
            }
        }
        return ans;
    }
}