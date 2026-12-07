_**Depth-First Search (DFS)**_

_**Introduction**_

For my Algorithms project, i'd to research and implement 
the Depth-First Search (DFS) algorithm using Java.

_**What is Depth-First Search?**_

Depth-First Search is an algorithm used to search or traverse trees and graphs. 
It looks at each branch as far as possible before backtracking and looking at another branch.

For this project, I focused on DFS using a binary tree and recursion.

_**How it works**_

1. Start at the root node.

2. Check if the current node is empty.

3. Check if the current node contains the target value.

4. Search the left branch.

5. If the target has not been found, search the right branch.

6. Return true if the target is found otherwise false.

_**What My Files Do**_

Node.java creates the individual nodes for the binary tree. 
Each node stores an integer value and contains references to its left and right children. 
It also contains a constructur that sets the value when a new node is created.

DepthFirstSearch.java file contains the main recursive DFS algorithm. 
It checks the current node for the target value before searching the left branch and then the right branch.
It returns true if the value is found and false if the value doesn't exist.

TestingDFS.java demonstrates how the DFS algorithm works using a simple binary tree with seven nodes inside. 
It searches for 2 different values, one that exists in the tree and one that doesn't. 
The results are displayed in the console to demonstrate the behaviour of the algorithm.

DepthFirstSearchTest.java file contains 6 JUnit tests used to check that the DFS works correctly in different situations. 
This includes searching an empty tree, finding the root node, finding the left and right children, finding a deeper node and searhing for a value that doesn't exist. 
All 6 tests passed successfully.

_**Demostration of DFS**_

The binary tree used in my implementation contains seven nodes.

              10
           /      \
          20      30
         /  \    /  \
        40  50  60  70

When you're searching for 50, DFS visits these nodes:
10 -> 20 -> 40 -> 50

The algorithm should return true because the value exists.

When searching for 100, the algorithm searches the entire tree and returns false because it doesn't exist.

_**How to Run**_

1. Clone the GitHub repository.

2. Open the project in IntelliJ IDEA.

3. Reload the Maven dependencies.

4. Open TestingDFS.java.

5. Run the main method.

_**Expected Output**_

Search for 50 return true

Search for 100 return false

_**Testing**_

I used JUnit to test the behaviour of my DFS implementation.

These tests were completed:

* Searching an empty tree.

* Searching for the root node.

* Searching for the left child.

* Searching for the right child.

* Searching for a deeper node.

* Searching for a value that does not exist.

All 6 Junit tests passed.

To run the tests, you've to open DepthFirstSearchTest.java and run the test class in IntelliJ.

_**Time Complexity**_

The best case is O(1) because the target is found at the root node

The average case is O(n) assuming the target is equally likely to be at any node, about half the nodes are checked on average. 

Finally, the worst case complexity is O(n) because every node must be checked.


_**Space Complexity**_

The space complexity of recursive DFS depends on its structure and height of the tree.

Balanced tree is O(log n).

Less additional memory is required because the tree has fewer levels

Skewed tree is O(n)

More additional memory is required because the tree can have as many levels as nodes.

DFS uses recursion, which means that method calls are stored on the call stack. The deeper the algorithm travels into the tree, the more memory is required to store these calls.

In the worst case, the space complexity is O(n).

_**Advantages**_

* It's simple to implement using recursion.
* Can stop searching once the target is found.
* Useful for exploring deep branches.
* Uses relatively little additional memory for balanced binary trees.

_**Disadvantages**_

* May search unnecessary branches before finding the target
* Very deep trees can cause a stack overflow.

_**Real-World Uses**_

* Searching through folders and files.
* Exploring possible paths.
* Detecting cycles in graphs using additional tracking.

_**References**_

W3Schools -
https://www.w3schools.com/dsa/dsa_algo_graphs_traversal.php

Programiz -
https://www.programiz.com/dsa/graph-dfs

Codecademy -
https://www.codecademy.com/article/depth-first-search-dfs-algorithm

GeeksforGeeks -
https://www.geeksforgeeks.org/artificial-intelligence/depth-first-search-dfs-for-artificial-intelligence/

_**AI Useage**_

I used Chatgpt and a bit of copilot fo explain why i need parts of code - the function of it interms of DFS.

It helped me know what JUnit tests I needed to create.

I used copilot to help debug tests that didn't pass.

I also created a gif with chatgpt like my data structure one to help understand DFS visually as I reaaly liked that one last time.
