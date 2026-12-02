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
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
    
    int n=s.length();
    parent = new int[n];
    for(int i=0;i<n;i++)
    {
        parent[i]=i;
    }
    for(List<Integer> l:pairs)
    {
        int pa=find(l.get(0));
        int pb=find(l.get(1));
        if(pa!=pb)
        {
            parent[pb]=pa;
        }
    }
    Map<Integer,PriorityQueue<Character>> map = new HashMap<>();
    for(int i=0;i<n;i++)
    {
        int root=find(i);
        map.putIfAbsent(root,new PriorityQueue());
        map.get(root).add(s.charAt(i));
    }
    StringBuffer sb = new StringBuffer();
    for(int i=0;i<n;i++)
    {
        int root = find(i);
        sb.append(map.get(root).poll());
    }
    return sb.toString();

    }
}