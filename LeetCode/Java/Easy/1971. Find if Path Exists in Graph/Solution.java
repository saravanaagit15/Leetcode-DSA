class Solution {
    int[] parent;
    public int find(int x)
    {
        if(parent[x]!=x)
        {
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        parent = new int[n];
        for(int i=0;i<n;i++)
        {
            parent[i]=i;
        }
        for(int[] i : edges)
        {
            int pa=find(i[0]);
            int pb=find(i[1]);
            if(pa!=pb)
            {
                parent[pb]=pa;
            }
        }
        if(find(source)==find(destination))
        {
            return true;
        }
        else{
            return false;
        }

        
    }
}