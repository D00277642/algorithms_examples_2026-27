package ProjectDFS;

public class TestingDFS {
    public static void main(String[] args) {
        //Creates the root node
        Node root = new Node(10);

        //Creates the left and right children
        root.left = new Node(20);
        root.right = new Node(30);
        //Adds more nodes to the tree
        root.left.left = new Node(40);
        root.left.right = new Node(50);
        root.right.left = new Node(60);
        root.right.right = new Node(70);

        //creates a DFS object
        DepthFirstSearch dfs = new DepthFirstSearch();
        //Searches for a value in the tree
        System.out.println("Search for 50: " + dfs.search(root, 50));
        //Searches for a value that doesn't exist
        System.out.println("Search for 100: " + dfs.search(root, 100));
    }
}