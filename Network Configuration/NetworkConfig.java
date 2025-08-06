import java.util.*;
class sample{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        char[]arr=s.toCharArray();
        Map<Character,List<Character>> adj=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            adj.put(arr[i],new ArrayList<>());
        }
        int ed=sc.nextInt();
        for(int i=0;i<ed;i++){
            char a=sc.next().charAt(0);
            char b=sc.next().charAt(0);
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        char st=sc.next().charAt(0);
        bfs(st,adj,arr.length);
    }

    static void bfs(char st,Map<Character,List<Character>> adj,int V){
        boolean []visited=new boolean[26];
        Queue<Character> q=new LinkedList<>();
        q.add(st);
        while(!q.isEmpty()){
            char c=q.poll();
            System.out.print(c+" ");
            visited[c-65]=true;
            for(char ch:adj.get(c)){
                if(!visited[ch-65]){
                    q.add(ch);
                    visited[ch-65]=true;
                }
            }
        }
    }
}
