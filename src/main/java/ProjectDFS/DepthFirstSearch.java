package ProjectDFS;

public class DepthFirstSearch {
    //Searches the tree for a targt value
    public boolean search(Node node, int target) {
        //Checks if the node is empty
        if (node == null) {
            return false;
        }
        //Checks if the target has been found
        if (node.value == target) {
            return true;
        }
        //Searches the left branch
        if (search(node.left, target)) {
            return true;
        }
        //Searhes the right branch
        return search(node.right, target);
    }
}