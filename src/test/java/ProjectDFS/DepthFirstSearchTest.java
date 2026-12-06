package ProjectDFS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DepthFirstSearchTest {

    //Tests searching an empty tree
    @Test
    public void testEmptyTree() {
        //Creates a DFS Object
        DepthFirstSearch dfs = new DepthFirstSearch();
        //Checks that searching an empty tree returns false
        assertFalse(dfs.search(null, 50));
    }

    //test searching for the root node
    @Test
    public void testRootNode() {
        //Creates the root node
        Node root = new Node(10);
        //Creates a DFS object
        DepthFirstSearch dfs = new DepthFirstSearch();
        //Checks that the root value is found
        assertTrue(dfs.search(root, 10));
    }

    //Tests searching the left child
    @Test
    public void testLeftChild() {
        //Creates the root node
        Node root = new Node(10);
        //Creates the left child
        root.left = new Node(20);
        //Creates a DFS object
        DepthFirstSearch dfs = new DepthFirstSearch();
        //Checks that the left child is found
        assertTrue(dfs.search(root, 20));
    }

    //Test searching the right child
    @Test
    public void testRightChild() {
        //Creates the root node
        Node root = new Node(10);
        //Creates the left and right children
        root.left = new Node(20);
        root.right = new Node(30);
        //Creates a DFS object
        DepthFirstSearch dfs = new DepthFirstSearch();
        //Checks that the right child is found
        assertTrue(dfs.search(root, 30));
    }

    //Tests searching for a deeper node
    @Test
    public void testDeeperNode() {
        //Creates the root node
        Node root = new Node(10);
        //Creates the left child
        root.left = new Node(20);
        //Creates a deeper node
        root.left.left = new Node(40);
        //Creates a DFS object
        DepthFirstSearch dfs = new DepthFirstSearch();
        //Checks that the deeper node is found
        assertTrue(dfs.search(root, 40));
    }

    //Test searching for a value that does not exist
    @Test
    public void testValueNotFound() {
        //Creates the root node
        Node root = new Node(10);
        //Creates the left and right children
        root.left = new Node(20);
        root.right = new Node(30);
        //Creates a DFS object
        DepthFirstSearch dfs = new DepthFirstSearch();
        //Checks that a missing value returns false
        assertFalse(dfs.search(root, 100));
    }

}