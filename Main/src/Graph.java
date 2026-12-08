import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Graph {
    private ArrayList<Node> graphNodes = new ArrayList<Node>();
    private Node goal;
    private Node current;
    public Graph(){
        Node sci = new Node("Science Building",8,16);
        Node bit = new Node("Business and IT Building",10,18);
        Node erc = new Node("Energy Research Centre",10,20);
        Node sha = new Node("Shawenjigewining Hall",10,22);
        Node ace = new Node("ACE",3,23);
        Node eng = new Node("OPG Engineering Building",4,23);
        Node crwc = new Node("Campus Recreation and Wellness Centre",2,16);
        Node lib = new Node("Library",7,22);
        Node a24 = new Node("Aisle 24",6,21);
        Node u5 = new Node("U5 Building",4,26);
        Node sirc = new Node("Software Informatics and Research Centre",4,30);
        Node cfh = new Node("Campus Field House",4,32);
        Node cc = new Node("Campus Corners",16,27);
        Node cic = new Node("Campus Ice Centre",8,35);
        Node f1 = new Node("Founders 1 Parking Lot",12,20);
        Node f2 = new Node("Founders 2 Parking Lot",8,26);
        Node f3 = new Node("Founders 3 Parking Lot",8,33);
        Node f4 = new Node("Founders 4 Parking Lot",5,31);
        Node tims = new Node("Tim Horton's",7,14);
        Node up = new Node("University Pavilion",2,12);
        Node wv1 = new Node("West Village Residence Building 1",0,12);
        Node wv2 = new Node("West Village Residence Building 2",0,10);
        Node sv = new Node("South Village Residence",6,6);
        Node s = new Node("Starbucks",8,8);
        Node bs1 = new Node("Conlin @ Founders Bus Stop",5,29);
        Node bs2 = new Node("Bus Loop Stop 1",8,12);
        Node vasos = new Node("Vaso's Field",8,31);
        Node c3 = new Node("Commencement 3 Parking Lot",8,3);
        Node bs3 = new Node("Bus Loop Stop 2",10,12);
        Node bs4 = new Node("Bus Loop Stop 3",8,10);
        Node bs5 = new Node("Bus Loop Stop 4",10,10);
        Node simcoe = new Node("Simcoe Village Residence",20,14);
        Node gb = new Node("Grounds Building",0,7);
        Node cs = new Node("Campus Store",8,14);
        Node cerl = new Node("Clean Energy Research Lab",0,26);
        Node sc = new Node("Student Centre",12,14);
        Node cir = new Node("Centre for Innovation and Research",14,17);
        Node eic = new Node("Energy Innovation Centre",15,16);
        Node ssb = new Node("Student Services Building",16,17);
        Node cfce = new Node("Centre for Collaborative Education",17,19);
        sci.addEdge(tims,4);
        sci.addEdge(crwc,6);
        sci.addEdge(bit,3);
        sci.addEdge(lib,8);
        bit.addEdge(lib,6);
        bit.addEdge(erc,2);
        bit.addEdge(f1,6);
        erc.addEdge(lib,4);
        erc.addEdge(sha,2);
        erc.addEdge(f1,4);
        sha.addEdge(lib,3);
        sha.addEdge(f1,2);
        sha.addEdge(f2,5);
        lib.addEdge(a24,2);
        lib.addEdge(f2,6);
        lib.addEdge(eng,4);
        eng.addEdge(f2,8);
        eng.addEdge(ace,1);
        eng.addEdge(u5,5);
        u5.addEdge(f2,6);
        u5.addEdge(sirc,8);
        sirc.addEdge(bs1,3);
        sirc.addEdge(f4,2);
        sirc.addEdge(cfh,4);
        cfh.addEdge(f4,2);
        cfh.addEdge(f3,7);
        cfh.addEdge(vasos,8);
        cic.addEdge(f3,3);
        bs1.addEdge(vasos,9);
        bs1.addEdge(cc,20);
        tims.addEdge(crwc,7);
        tims.addEdge(bs2,3);
        tims.addEdge(sv,12);
        crwc.addEdge(wv1,5);
        crwc.addEdge(up,8);
        up.addEdge(sv,11);
        up.addEdge(wv2,7);
        bs2.addEdge(bs4,2);
        bs2.addEdge(bs3,2);
        bs4.addEdge(bs5,2);
        bs4.addEdge(s,3);
        s.addEdge(c3,11);
        f3.addEdge(vasos,6);
        f4.addEdge(vasos,8);
        wv1.addEdge(wv2,2);
        tims.addEdge(cs,1);
        bs3.addEdge(sc,3);
        sc.addEdge(cir,8);
        sc.addEdge(eic,10);
        cir.addEdge(eic,5);
        cir.addEdge(ssb,4);
        eic.addEdge(ssb,3);
        ssb.addEdge(cfce,9);
        wv2.addEdge(gb,5);
        cerl.addEdge(u5,8);
        simcoe.addEdge(bs3,20);
        simcoe.addEdge(ssb,17);
        simcoe.addEdge(sc,16);
        cs.addEdge(bs2,2);
        this.graphNodes.add(sci);
        this.graphNodes.add(bit);
        this.graphNodes.add(erc);
        this.graphNodes.add(sha);
        this.graphNodes.add(lib);
        this.graphNodes.add(eng);
        this.graphNodes.add(ace);
        this.graphNodes.add(u5);
        this.graphNodes.add(sirc);
        this.graphNodes.add(crwc);
        this.graphNodes.add(a24);
        this.graphNodes.add(up);
        this.graphNodes.add(cfh);
        this.graphNodes.add(vasos);
        this.graphNodes.add(cic);
        this.graphNodes.add(tims);
        this.graphNodes.add(s);
        this.graphNodes.add(wv1);
        this.graphNodes.add(wv2);
        this.graphNodes.add(sv);
        this.graphNodes.add(c3);
        this.graphNodes.add(cc);
        this.graphNodes.add(bs1);
        this.graphNodes.add(bs2);
        this.graphNodes.add(f1);
        this.graphNodes.add(f2);
        this.graphNodes.add(f3);
        this.graphNodes.add(f4);
        this.goal = cic;
        this.current = sv;
    }

    public ArrayList<Node> getNodes(){
        return this.graphNodes;
    }

    public void setGoalNode(String name){
        Node goalNode = findNode(name);
        if (goalNode != null){
            this.goal = goalNode;
        }
        else{
            return;
        }
    }

    public void randomizeGoalNode(){
        Random rng = new Random();
        this.goal = graphNodes.get(rng.nextInt(graphNodes.size()));
    }

    public Node getGoalNode(){
        return this.goal;
    }

    public void setCurrentNode(Node node){
        this.current = node;
    }

    public void randomizeCurrentNode(){
        Random rng = new Random();
        this.current = graphNodes.get(rng.nextInt(graphNodes.size()));
    }

    public Node getCurrentNode(){
        return this.current;
    }

    public Node findNode(String name){
        for (Node graphNode : graphNodes) {
            if (Objects.equals(graphNode.getName(), name)){
                return graphNode;
            }
        }
        return null;
    }

    public void randomizeEdgeDeletion(){
       Random rng = new Random();
       Node currentNode = this.current;
       for (int i = rng.nextInt(20); i > 0; i--){
           randomizeCurrentNode();
           this.current.deleteEdge(this.current.getEdge(rng.nextInt(this.current.getEdgeList().size())));
       }
       this.current = currentNode;
    }
}