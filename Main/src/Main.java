import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Graph map = new Graph();
        Random rng = new Random();
        System.out.println("Before: " + map.getCurrentNode().getEdgeList());
        map.getCurrentNode().deleteEdge(map.getCurrentNode().getEdge(rng.nextInt(map.getCurrentNode().getEdgeList().size())));
        System.out.println("After: " + map.getCurrentNode().getEdgeList());
    }
}
