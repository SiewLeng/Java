// https://www.hackerrank.com/challenges/java-vistor-pattern/problem?isFullScreen=true

import java.util.*;

enum Color {
    RED, GREEN
}

abstract class Tree {

    private int value;
    private Color color;
    private int depth;

    public Tree(int value, Color color, int depth) {
        this.value = value;
        this.color = color;
        this.depth = depth;
    }

    public int getValue() {
        return value;
    }

    public Color getColor() {
        return color;
    }

    public int getDepth() {
        return depth;
    }

    public abstract void accept(TreeVis visitor);
}

class TreeNode extends Tree {

    private ArrayList<Tree> children = new ArrayList<>();

    public TreeNode(int value, Color color, int depth) {
        super(value, color, depth);
    }
    
    @Override
    public void accept(TreeVis visitor) {
        visitor.visitNode(this);

        for (Tree child : children) {
            child.accept(visitor);
        }
    }

    public void addChild(Tree child) {
        children.add(child);
    }
}

class TreeLeaf extends Tree {

    public TreeLeaf(int value, Color color, int depth) {
        super(value, color, depth);
    }
    
    @Override
    public void accept(TreeVis visitor) {
        visitor.visitLeaf(this);
    }
}

abstract class TreeVis
{
    public abstract int getResult();
    public abstract void visitNode(TreeNode node);
    public abstract void visitLeaf(TreeLeaf leaf);

}

class SumInLeavesVisitor extends TreeVis {
    private int result = 0;
    
    @Override
    public int getResult() {
      	//implement this
        return result;
    }
    
    @Override
    public void visitNode(TreeNode node) {
        //implement this
    }
    
    @Override
    public void visitLeaf(TreeLeaf leaf) {
      	//implement this
        result += leaf.getValue();
    }
}

class ProductOfRedNodesVisitor extends TreeVis {
    private int result = 1;
    
    @Override
    public int getResult() {
      	//implement this
        return result;
    }
    
    @Override
    public void visitNode(TreeNode node) {
      	//implement this
        if (node.getColor() == Color.RED) {
            result *= node.getValue();
        }
    }
    
    @Override
    public void visitLeaf(TreeLeaf leaf) {
      	//implement this
        if (leaf.getColor() == Color.RED) {
            result *= leaf.getValue();
        }
    }
}

class FancyVisitor extends TreeVis {
    private int result = 0;
    
    @Override
    public int getResult() {
      	//implement this
        return result >= 0 ? result : -result;
    }
    
    @Override
    public void visitNode(TreeNode node) {
    	//implement this
        if (node.getDepth() % 2 == 0) {
            result += node.getValue();
        }
    }
    
    @Override
    public void visitLeaf(TreeLeaf leaf) {
    	//implement this
        if (leaf.getColor() == Color.GREEN) {
            result -= leaf.getValue();
        }
    }
}

public class Solution_7 {
  
    public static Tree solve() throws Exception {
        //read the tree from STDIN and return its root as a return value of this function
        try(Scanner sc = new Scanner(System.in)) {
            int numOfNodes = sc.nextInt();
            int[] valueOfNodes = new int[numOfNodes];
            Color[] colorOfNodes = new Color[numOfNodes];
            for (int i = 0; i < numOfNodes; i++) {
                valueOfNodes[i] = sc.nextInt();
            }
            for (int i = 0; i < numOfNodes; i++) {
                colorOfNodes[i] = sc.nextInt() == 0 ? Color.RED : Color.GREEN;
            }
        Map<Integer, List<Integer>> childrenMap = new TreeMap<>();
            for (int i = 0; i < numOfNodes - 1; i++) {
                int parent = sc.nextInt() - 1;
                int child = sc.nextInt() - 1;
                if (!childrenMap.containsKey(parent)) {
                    childrenMap.put(parent, new ArrayList<>(List.of(child)));
                } else {
                    childrenMap.get(parent).add(child);
                }
            }
            Tree[] nodes = new Tree[numOfNodes]; 
            for (int parentIndex: childrenMap.keySet()) {
                if (parentIndex == 0) {
                    nodes[parentIndex] = new TreeNode(valueOfNodes[parentIndex], colorOfNodes[parentIndex], 0);
                }
                for (int childIndex: childrenMap.get(parentIndex)) {
                    if (childrenMap.get(childIndex) != null) {
                        // child node is also parent node
                        nodes[childIndex] = new TreeNode(valueOfNodes[childIndex], colorOfNodes[childIndex], nodes[parentIndex].getDepth() + 1);
                    } else {
                        // child node is leaf node
                        nodes[childIndex] = new TreeLeaf(valueOfNodes[childIndex], colorOfNodes[childIndex], nodes[parentIndex].getDepth() + 1);
                    }
                    ((TreeNode)nodes[parentIndex]).addChild(nodes[childIndex]);   
                }
            }
            return nodes[0];
        } 
    }

    public static void main(String[] args) throws Exception {
      	Tree root = solve();
		SumInLeavesVisitor vis1 = new SumInLeavesVisitor();
      	ProductOfRedNodesVisitor vis2 = new ProductOfRedNodesVisitor();
      	FancyVisitor vis3 = new FancyVisitor();

      	root.accept(vis1);
      	root.accept(vis2);
      	root.accept(vis3);

      	int res1 = vis1.getResult();
      	int res2 = vis2.getResult();
      	int res3 = vis3.getResult();

      	System.out.println(res1);
     	System.out.println(res2);
    	System.out.println(res3);
	}
}