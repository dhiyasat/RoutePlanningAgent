import java.util.ArrayList;
import java.util.Objects;

public class Graph {
    private ArrayList<Node> graphNodes = new ArrayList<Node>();
    private Node goal;
    private Node current;
    public Graph(){
        Node sci = new Node("SCI",8,16);
        Node bit = new Node("BIT",10,18);
        Node erc = new Node("ERC",10,20);
        Node sha = new Node("SHA",10,22);
        Node ace = new Node("ACE",3,23);
        Node eng = new Node("ENG",4,23);
        Node crwc = new Node("CRWC",2,16);
        Node lib = new Node("Library",7,22);
        Node a24 = new Node("Aisle 24",6,21);
        Node u5 = new Node("U5",4,26);
        Node sirc = new Node("SIRC",4,30);
        Node cfh = new Node("CFH",4,32);
        Node cc = new Node("CC",16,27);
        Node cic = new Node("Campus Ice Centre",8,35);
        Node f1 = new Node("Founders 1",12,20);
        Node f2 = new Node("Founders 2",8,26);
        Node f3 = new Node("Founders 3",8,33);
        Node f4 = new Node("Founders 4",5,31);
        Node tims = new Node("Tims",7,14);
        Node up = new Node("UP",2,12);
        Node wv1 = new Node("West Village 1",0,10);
        Node wv2 = new Node("West Village 2",0,12);
        Node sv = new Node("South Village",6,6);
        Node s = new Node("Starbucks",8,8);
        Node bs1 = new Node("Bus Stop 1",11,29);
        Node bs2 = new Node("Bus Stop 2",8,12);
        Node vasos = new Node("Vaso's Field",8,31);
        Node c3 = new Node("C3",8,3);
        sci.addEdge(tims,4);
        sci.addEdge(crwc,6);
        sci.addEdge(bit,3);
        sci.addEdge(lib,8);
        bit.addEdge(sci,3);
        bit.addEdge(lib,6);
        bit.addEdge(erc,2);
        bit.addEdge(f1,6);
        erc.addEdge(bit,2);
        erc.addEdge(lib,4);
        erc.addEdge(sha,2);
        erc.addEdge(f1,4);
        sha.addEdge(erc,2);
        sha.addEdge(lib,3);
        sha.addEdge(f1,2);
        sha.addEdge(f2,5);
        lib.addEdge(sha,3);
        lib.addEdge(a24,2);
        lib.addEdge(f2,6);
        lib.addEdge(eng,4);
        lib.addEdge(erc,4);
        lib.addEdge(bit,6);
        lib.addEdge(sci,8);
        eng.addEdge(lib,4);
        eng.addEdge(f2,8);
        eng.addEdge(ace,1);
        eng.addEdge(u5,5);
        ace.addEdge(eng,1);
        u5.addEdge(eng,5);
        u5.addEdge(f2,6);
        u5.addEdge(sirc,8);
        sirc.addEdge(u5,8);
        sirc.addEdge(bs1,10);
        sirc.addEdge(f4,2);
        sirc.addEdge(cfh,4);
        cfh.addEdge(sirc,4);
        cfh.addEdge(f4,2);
        cfh.addEdge(f3,7);
        cfh.addEdge(vasos,8);
        cic.addEdge(f3,3);
        bs1.addEdge(sirc,10);
        bs1.addEdge(vasos,5);
        bs1.addEdge(cc,9);
        cc.addEdge(bs1,9);
        tims.addEdge(sci,4);
        tims.addEdge(crwc,7);
        tims.addEdge(bs2,3);
        tims.addEdge(sv,12);
        crwc.addEdge(wv1,5);
        crwc.addEdge(up,8);
        crwc.addEdge(tims, 7);
        crwc.addEdge(sci,6);
        up.addEdge(crwc,8);
        up.addEdge(sv,11);
        up.addEdge(wv2,7);
        wv1.addEdge(crwc,5);
        wv2.addEdge(up,7);
        sv.addEdge(tims,12);
        sv.addEdge(up,11);
        bs2.addEdge(tims,3);
        bs2.addEdge(s,5);
        s.addEdge(bs2,5);
        s.addEdge(c3,11);
        c3.addEdge(s,11);
        a24.addEdge(lib,2);
        f1.addEdge(sha,2);
        f1.addEdge(erc,4);
        f1.addEdge(bit,6);
        f2.addEdge(sha,5);
        f2.addEdge(lib,6);
        f2.addEdge(eng,8);
        f2.addEdge(u5,6);
        f3.addEdge(cic,3);
        f3.addEdge(vasos,6);
        f3.addEdge(cfh,7);
        f4.addEdge(cfh,2);
        f4.addEdge(sirc,2);
        f4.addEdge(vasos,8);
        vasos.addEdge(f3,6);
        vasos.addEdge(f4,8);
        vasos.addEdge(bs1,5);
        vasos.addEdge(cfh,8);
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
        this.goal = lib;
        this.current = sci;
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

    public Node getGoalNode(){
        return this.goal;
    }

    public void setCurrentNode(Node node){
        this.current = node;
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
}