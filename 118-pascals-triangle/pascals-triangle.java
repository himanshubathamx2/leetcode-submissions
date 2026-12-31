class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=1; i <= numRows; i++){
            List<Integer> row = findRow(i);
            ans.add(row);
        }
        return ans;
    }

    public List<Integer> findRow(int row){
        List<Integer> list =  new ArrayList<>();
        int prev = 1;
        list.add(prev);
        int c = 0;
        for(int i=1; i < row; i++){
            int res = (row - i) * prev;
            res = res / i;
            prev = res;
            list.add(res);
        }
        return list;
    }

}