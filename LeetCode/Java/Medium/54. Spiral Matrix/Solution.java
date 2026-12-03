class Solution {
    public List<Integer> spiralOrder(int[][] matrix) 
    {
        List<Integer> l1 = new ArrayList<>();
        int l=0;
        int r=matrix[0].length-1;
        int t=0;
        int b=matrix.length-1;
        while(t<=b && l<=r)
        {
            for(int i=l;i<=r;i++)
            {
                l1.add(matrix[t][i]);
            }
            t++;
            for(int i=t;i<=b;i++)
            {
                l1.add(matrix[i][r]);
            }
            r--;
            if(t<=b)
            {
                for(int i=r;i>=l;i--)
                {
                    l1.add(matrix[b][i]);
                }
                b--;
            }
            if(l<=r)
            {
                for(int i=b;i>=t;i--)
                {
                    l1.add(matrix[i][l]);
                }
                l++;
            }
        }
        return l1;
    }
}