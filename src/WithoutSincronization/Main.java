package WithoutSincronization;

import WithoutSincronization.util.Logger;

import java.util.Scanner;

public class Main {

    public  static void main(String[] args) {

        Graph g = new Graph();
        Scanner sc = new Scanner(System.in);



        System.out.print("Choose the Verticies and the Edges: ");
        g.graphGenerator(sc.nextInt(), sc.nextInt());

        System.out.print("Choose how many times you want to calculate the pagerank: ");
        int interaction = sc.nextInt();
        PageRankAlg page = new PageRankAlg(g, interaction);

        System.out.print("Choose the Dumping Factor (use the . not the comma): ");
        g.dumpingFactorSize(sc.nextDouble());




        g.printGraph();
        page.printPageRank(page.pageRank());




    }

}
