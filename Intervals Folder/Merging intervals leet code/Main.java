//this problem in leet code input  will be provided
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        int[] temp=new int[2];
        temp[0]=intervals[0][0];
        temp[1]=intervals[0][1];
        ArrayList<int[]> arr = new ArrayList<>();
        for(int i=1;i<intervals.length;i++){
            if(temp[1]>=intervals[i][0]){
                temp[1]=Math.max(temp[1],intervals[i][1]);
            }else{
                arr.add(temp);
                temp=intervals[i];
            }
        }
        arr.add(temp);
        int[][] res=new int[arr.size()][2];
        for(int j=0;j<arr.size();j++){
            
            res[j][0] = arr.get(j)[0];
            res[j][1] = arr.get(j)[1];

        }
        return res;
        
    }
}