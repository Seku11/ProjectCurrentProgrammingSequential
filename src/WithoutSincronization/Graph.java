package WithoutSincronization;

import WithoutSincronization.util.Logger;

import java.util.*;

public class Graph {

    public Map<Node, List<Node>> graphList;
    public Double dumpingFactor;


    public Graph() {
        graphList = new HashMap<>();
    }

    public int edgesOUT(Node source){
       if(source == null || !graphList.containsKey(source)){
           return 0;
       }
        return  graphList.get(source).size();
    }

    public int edgesIN(Node source){
        if(source == null || !graphList.containsKey(source)){
            return 0;
        }
            int counter = 0;
        for (List<Node> in : graphList.values()) {
            if(in.contains(source)){
                counter++;
            }
        }
        return counter;
    }

    public void graphGenerator(int V, int E){
        if(V < 1 || E < 1){
            Logger.error("The numebers are Wrong");
            return;
        }

        List<Node> nodes = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            Node j = new Node(i);
            addNode(j);
            nodes.add(j);
        }

        Random rand = new Random();

        int counter = 0;

        while (counter < E){

            Node sources = nodes.get(rand.nextInt(V));
            Node destinations = nodes.get(rand.nextInt(V));

            if(sources.equals(destinations) || graphList.get(sources).contains(destinations)){
                counter++;
                continue;
            }else {
                addPath(sources, destinations);
                counter++;
            }
        }
    }

    public void addNode(Node node) {
        graphList.put(node, new ArrayList<>());
    }

    public void addPath(Node source, Node destination){
        graphList.get(source).add(destination);
    }

    public double graphSize(){
        return graphList.size();
    }

    public void dumpingFactorSize(Double n){
        if(n > 1) Logger.error("The number is too high");
        if(n < 0) Logger.error("can't be below 0");
        dumpingFactor = n;
    }

    public void printGraph()
    {
        if(graphList.isEmpty()){
            Logger.info("Graph is empty");
            return;
        }
        System.out.println("<<<<<<< GRAPH >>>>>>>>");
            for (Map.Entry<Node, List<Node>> entry : graphList.entrySet()) {
               Node first = entry.getKey();
               List<Node> neighbors = entry.getValue();
               System.out.print(first.getID() + "->");
                   if(neighbors.isEmpty()){
                       System.out.print("There are no connections");
                   }else {
                       for (Node neighbor : neighbors) {
                           System.out.print(" " + neighbor.getID() + " ");
                       }
                   }
                   System.out.println();
             }
            System.out.println("<<<<<<<=======>>>>>>>>");
    }

    }



