package WithoutSincronization;

import WithoutSincronization.util.Logger;

import java.util.Scanner;

public class Main {

    public  static void main(String[] args) {

        Graph g = new Graph();
        Scanner sc = new Scanner(System.in);

        PageRankAlg j = new PageRankAlg();

        System.out.print("Choose the Verticies and the Edges: ");
        g.GraphGenerator(sc.nextInt(), sc.nextInt());

        System.out.print("Choose how many times you want to calculate the pagerank: ");
        j.NumberOfIterations(sc.nextInt());

        System.out.print("Choose the Dumping Factor: ");
        g.DumpingFactorSize(sc.nextDouble());

        g.printGraph();

    }

}
