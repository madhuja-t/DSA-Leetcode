class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> map = new TreeMap<>();
        List<Integer> l = new ArrayList<>();

        for(int i=0;i<bulbs.size();i++){
            int ele = bulbs.get(i);
            map.put(ele, map.getOrDefault(ele,0)+1);
        }
        for(Map.Entry<Integer,Integer> e : map.entrySet()){
            int freq = e.getValue();
            if(freq%2 !=0){
                l.add(e.getKey());
            }
        }
        return l;
    }
}