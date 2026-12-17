class Solution {
    public String[] findRelativeRanks(int[] score) {
        String ans[] = new String[score.length];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int x:score){
            pq.add(x);
        }
        HashMap<Integer,String> map = new HashMap<>();
        int i=1;
        while(!pq.isEmpty()){
            if(i==1){
                map.put(pq.poll(),"Gold Medal");
            }
            else if(i==2){
                map.put(pq.poll(),"Silver Medal");
            }
            else if(i==3){
                map.put(pq.poll(),"Bronze Medal");
            }
            else{
                map.put(pq.poll(),Integer.toString(i));
            }
            i++;
        }
        for(i=0;i<score.length;i++){
            ans[i]=map.get(score[i]);
        }
        return ans;
    }
}

