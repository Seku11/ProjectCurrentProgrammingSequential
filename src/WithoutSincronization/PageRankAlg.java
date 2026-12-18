package WithoutSincronization;

import WithoutSincronization.util.Logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PageRankAlg{

    public int iterations;
    public Graph graph;
    public double nodeweigth;
    Map<Node, Double> oldWeightNodes = new HashMap<>();

    // starting weight for now just give the number 0.25


    public PageRankAlg(Graph graph,  int iterations) {
        this.graph = graph;
        this.iterations = iterations;
    }

    public void startingNodeweigth(double graphSize) {
        nodeweigth = 1 / graphSize;
            for(Node node : graph.graphList.keySet()){
                oldWeightNodes.put(node, nodeweigth);
            }
    }

    public void NumberOfIterations(int n){
        iterations = n;
    }

    /*
    1. keySet() prende tutti i nodi sorgente.
2. source rappresenta un nodo sorgente alla volta.
3. get(source) recupera la lista dei nodi verso cui punta.
4. contains(node) controlla se il nodo corrente è presente nella lista.
5. Se è presente, significa che source punta a node.
6. edgeslist.add(source) salva il nodo sorgente.
     */


    public  Map<Node, Double>  pageRank(){
        Map<Node, Double> newWeigthNodes = new HashMap<>();
        Map<Node, List<Node>> graphList = graph.graphList;
        int counter = 0;
        startingNodeweigth(graphList.size());

        double correctionDumpingFactor = (1 - this.graph.dumpingFactor)/graphList.size();
        double dumpingFactor = this.graph.dumpingFactor;

        for (Node node : graphList.keySet()) { // prendi le chiavi
            List<Node> edgeslist = new ArrayList<Node>();
            // caso stupido
                // caso inteliggente
                // tra tutte le chiavi prendi e controlla il valore della lista se contiene il nodo
                for(Node nodeList : graphList.keySet()){
                    if(graphList.get(nodeList).contains(node)) {
                        counter++;
                        edgeslist.add(nodeList);
                    }
                }
                // ora nella lista dei nodi che ci sono dentro AKA CHIAVI
                // aggiungile nel newWeights
                for (Node nodeListValues : edgeslist) {
                    newWeigthNodes.put(nodeListValues, nodeweigth/counter);
                    // sbaglaito perchè se lo calcoli 2 volte ne esce solo uno
                }
            }
            counter = 0;
        return  newWeigthNodes;
    }



    public Map<Node, Double> WeigthCalculatorNew(Node source){



        return null;
    }

    public void printPageRank(Map<Node, Double> pageRank)
    {
        if(pageRank.isEmpty()){
            Logger.info("PageRank is empty");
            return;
        }

        System.out.println("<<<<<<< PAGERANK >>>>>>>>");

        for (Map.Entry<Node, Double> entry : pageRank.entrySet()) {
            Node node = entry.getKey();
            Double weight = entry.getValue();

            System.out.println(node.getID() + " -> " + weight);
        }

        System.out.println("<<<<<<<=======>>>>>>>>");
    }











}
