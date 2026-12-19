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
    private long result = 0;
    
    @Override
    public int getResult() {
      	//implement this
        return (int) result;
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
    // private static final int MOD = 1_000_000_007;
    private static final int MOD = Math.powExact(10, 9) + 7;
    private long result = 1;
    
    @Override
    public int getResult() {
      	//implement this
        return (int) result;
    }
    
    @Override
    public void visitNode(TreeNode node) {
      	//implement this
        if (node.getColor() == Color.RED) {
            result = (result * node.getValue()) % MOD;
        }
    }
    
    @Override
    public void visitLeaf(TreeLeaf leaf) {
      	//implement this
        if (leaf.getColor() == Color.RED) {
           result = (result * leaf.getValue()) % MOD;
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

public class Solution_7_1 {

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
            Map<Integer, Set<Integer>> map = new HashMap<>();
            // key = node index
            // values = a set of neighbor index 
            for (int i = 0; i < numOfNodes - 1; i++) {
                int u = sc.nextInt() - 1;
                int v = sc.nextInt() - 1;
                if (map.get(u) == null) {
                    map.put(u, new HashSet<>());
                }
                map.get(u).add(v);
                 if (map.get(v) == null) {
                    map.put(v, new HashSet<>());
                }
                map.get(v).add(u);
                
            }
            Tree root = numOfNodes > 1 ? 
                new TreeNode(valueOfNodes[0], colorOfNodes[0], 0) : new TreeLeaf(valueOfNodes[0], colorOfNodes[0], 0);
            Tree[] nodes = new Tree[numOfNodes];
            nodes[0] = root;
            if (root instanceof TreeNode) {
                Queue<Integer> queue = new ArrayDeque<>();
                queue.add(0);
                while (!queue.isEmpty()) {
                    int index = queue.remove();
                    Set<Integer> childrenIndex = map.get(index);
                    for (int childIndex: childrenIndex) {
                        map.get(childIndex).remove(index);
                        boolean hasChildren = !map.get(childIndex).isEmpty();
                        Tree child;
                        if (hasChildren) {
                            child = new TreeNode(valueOfNodes[childIndex], colorOfNodes[childIndex], nodes[index].getDepth() + 1);
                        } else {
                            child = new TreeLeaf(valueOfNodes[childIndex], colorOfNodes[childIndex], nodes[index].getDepth() + 1);
                        }
                        nodes[childIndex] = child;
                        ((TreeNode)nodes[index]).addChild(child);
                        queue.add(childIndex);
                    }
                }
            }
            return root;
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

      	long res1 = vis1.getResult();
      	long res2 = vis2.getResult();
      	long res3 = vis3.getResult();

      	System.out.println(res1);
     	System.out.println(res2);
    	System.out.println(res3);
	}
}