import java.util.*;
public class Graph {
    static class Edge{
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w){
            this.src = s;
            this.dest = d;
            this.wt = w;



        }
    }

    public static void main(String args[]){
        int v = 5;
        ArrayList<Edge>[] graph = new ArrayList[v]; //null
        for(int i=0; i<v; i++){
            graph[i] = new ArrayList<>();

        }

        // 0 vertex
        graph[0].add(new Edge(s: 0, d: 1, 5));

        //1 vertex
         graph[1].add(new Edge(s:1, d: 0, 5));
         graph[1].add(new Edge(s:1, d: 2, 1));
         graph[1].add(new Edge(s:1, d: 3, 3));

         // 2 vertex
        graph[2].add(new Edge(s:2, d:1, 1));
        graph[2].add(new Edge(s:2, d:3, 1));
        graph[2].add(new Edge(s:2, d:4, 4));

        //3 vertex
        graph[3].add(new Edge(s:3, d:1, 3));
        graph[3].add(new Edge(s:3, d:2, 1));


        // 4 vertex

        graph[4].add(new Edge(s:4, d:2, 2));

        // 2 neighbours
        for(int i=0; i<graph[2].size(); i++){
            Edge e = graph[2].get(i);
            System.out.println(e.dest);
        }
















    

    }
    
}
