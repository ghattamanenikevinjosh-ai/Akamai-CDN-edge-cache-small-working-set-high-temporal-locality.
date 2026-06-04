class SplayNode {
    int key;
    SplayNode left, right, parent;

    SplayNode(int key) {
        this.key = key;
    }
}

class SplayTree {
    SplayNode root;

    // Left Rotation
    void rotateLeft(SplayNode x) {
        SplayNode y = x.right;
        if (y == null) return;

        x.right = y.left;
        if (y.left != null)
            y.left.parent = x;

        y.parent = x.parent;

        if (x.parent == null)
            root = y;
        else if (x == x.parent.left)
            x.parent.left = y;
        else
            x.parent.right = y;

        y.left = x;
        x.parent = y;
    }

    // Right Rotation
    void rotateRight(SplayNode x) {
        SplayNode y = x.left;
        if (y == null) return;

        x.left = y.right;
        if (y.right != null)
            y.right.parent = x;

        y.parent = x.parent;

        if (x.parent == null)
            root = y;
        else if (x == x.parent.left)
            x.parent.left = y;
        else
            x.parent.right = y;

        y.right = x;
        x.parent = y;
    }

    // Splay Operation
    void splay(SplayNode x) {
        while (x.parent != null) {

            SplayNode p = x.parent;
            SplayNode g = p.parent;

            // Zig
            if (g == null) {
                if (x == p.left)
                    rotateRight(p);
                else
                    rotateLeft(p);
            }

            // Zig-Zig
            else if ((x == p.left) == (p == g.left)) {

                if (x == p.left) {
                    rotateRight(g);
                    rotateRight(p);
                } else {
                    rotateLeft(g);
                    rotateLeft(p);
                }
            }

            // Zig-Zag
            else {

                if (x == p.left) {
                    rotateRight(p);
                    rotateLeft(g);
                } else {
                    rotateLeft(p);
                    rotateRight(g);
                }
            }
        }
        root = x;
    }

    // BST Insert
    void insert(int key) {
        SplayNode z = root;
        SplayNode p = null;

        while (z != null) {
            p = z;
            if (key < z.key)
                z = z.left;
            else
                z = z.right;
        }

        z = new SplayNode(key);
        z.parent = p;

        if (p == null)
            root = z;
        else if (key < p.key)
            p.left = z;
        else
            p.right = z;
    }

    // Search and Splay
    SplayNode search(int key) {
        SplayNode cur = root;

        while (cur != null) {

            if (cur.key == key) {
                splay(cur);
                return cur;
            }

            if (key < cur.key)
                cur = cur.left;
            else
                cur = cur.right;
        }

        return null;
    }

    // Inorder Traversal
    void inorder(SplayNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }
}

public class SplayTreeDemo {

    public static void main(String[] args) {

        SplayTree tree = new SplayTree();

        int[] insertKeys = {
            30, 15, 50, 10, 20, 40, 60, 5, 25
        };

        for (int key : insertKeys)
            tree.insert(key);

        System.out.println("Initial Inorder Traversal:");
        tree.inorder(tree.root);
        System.out.println();

        int[] accesses = {
            40, 5, 40, 25, 5, 40, 5
        };

        System.out.println("\nSplaying Sequence:");

        for (int key : accesses) {
            tree.search(key);
            System.out.println("Accessed " + key +
                    " -> Root = " + tree.root.key);
        }

        System.out.println("\nFinal Inorder Traversal:");
        tree.inorder(tree.root);
    }
}