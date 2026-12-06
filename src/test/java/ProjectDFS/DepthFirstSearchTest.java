package ProjectDFS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DepthFirstSearchTest {

    //tests searching an empty tree
    @Test
    public void testEmptyTree() {

        //Creates a DFS Object
        DepthFirstSearch dfs = new DepthFirstSearch();

        //checks that searching an empty tree returns false
        assertFalse(dfs.search(null, 50));
    }
}