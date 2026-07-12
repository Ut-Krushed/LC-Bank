class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalgas = 0;
        int totalcost =0;
        for(int i=0;i<gas.length;i++){
            totalgas+=gas[i];
        }
        for(int i=0;i<cost.length;i++){
            totalcost+=cost[i];
        }
        if(totalcost>totalgas) return -1;
        int curgas=0;
        int start=0;
        for(int i=0;i<gas.length;i++){
            curgas+=gas[i]-cost[i];

            if(curgas<0){
                curgas =0;
                start = i+1;
                continue;
            }
        }
        return start;

    }
}