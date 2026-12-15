package WithoutSincronization;

import WithoutSincronization.util.Logger;

import java.util.*;

public class Graph {

    private Map<Node, List<Node>> graphList;
    public int nodeWeight = 0;
    public Double dumpingFactor;

    /*
         fare nodeWeight QUA

         farlo nel PageRank alg
     */



    public Graph() {
        graphList = new HashMap<>();
    }

    public void GraphGenerator (int V, int E){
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

    public void removeNode(Node node){
        if(node == null){
            Logger.error("Node is Null");
            return;
        }else{
            graphList.remove(node);
            for (List<Node> neighbors : graphList.values()) {
                neighbors.removeIf(n -> n.equals(node));
            }
        }
    }

    public void DumpingFactorSize (Double n){
        if(n > 1) Logger.error("The number is too high");
        if(n < 0) Logger.error("can't be below 0");
        dumpingFactor = n;
    }

    public void removeEdge(Node source, Node destination)
    {
        if(source == null) {
            Logger.error("The source is Null");
            return;
        }
        if(destination == null){
            Logger.error("Destination is null");
            return;
        }
        List<Node> neighboards = graphList.get(source);

        if(neighboards == null ){
            Logger.error("Destination is null");
            return;
        }

        neighboards.removeIf(n -> n.equals(destination));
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



