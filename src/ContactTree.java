public class ContactTree {

    private TreeNode root;
    private int size;
    private int visitCount;

    public boolean insert(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }
        int sizeBefore = size;
        root = insert(root, contact);
        return size > sizeBefore;
    }

    private TreeNode insert(TreeNode node, Contact contact) {
        if (node == null) {
            size++;
            return new TreeNode(contact);
        }
        int comparison = contact.getName().compareTo(node.contact.getName());
        if (comparison < 0) {
            node.left = insert(node.left, contact);
        } else if (comparison > 0) {
            node.right = insert(node.right, contact);
        }
        return node;
    }

    public Contact find(String name) {
        visitCount = 0;
        Contact result = (name == null) ? null : find(root, name);
        System.out.println("\"" + name + "\" aranırken " + visitCount + " düğüme bakıldı.");
        return result;
    }

    private Contact find(TreeNode node, String name) {
        if (node == null) {
            return null;
        }
        visitCount++;
        int comparison = name.compareTo(node.contact.getName());
        if (comparison == 0) {
            return node.contact;
        } else if (comparison < 0) {
            return find(node.left, name);
        } else {
            return find(node.right, name);
        }
    }

    public boolean delete(String name) {
        if (name == null) {
            return false;
        }
        int sizeBefore = size;
        root = delete(root, name);
        return size < sizeBefore;
    }

    private TreeNode delete(TreeNode node, String name) {
        if (node == null) {
            return null;
        }
        int comparison = name.compareTo(node.contact.getName());
        if (comparison < 0) {
            node.left = delete(node.left, name);
            return node;
        }
        if (comparison > 0) {
            node.right = delete(node.right, name);
            return node;
        }


        if (node.left == null) {
            size--;
            return node.right;
        }
        if (node.right == null) {
            size--;
            return node.left;
        }

        TreeNode successor = node.right;
        while (successor.left != null) {
            successor = successor.left;
        }
        node.contact = successor.contact;
        node.right = delete(node.right, successor.contact.getName());
        return node;
    }

    public void printInOrder() {
        printInOrder(root);
    }

    private void printInOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        printInOrder(node.left);
        System.out.println(node.contact);
        printInOrder(node.right);
    }

    public void printPreOrder() {
        printPreOrder(root);
    }

    private void printPreOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        System.out.println(node.contact);
        printPreOrder(node.left);
        printPreOrder(node.right);
    }

    public int size() {
        return size;
    }

    public int height() {
        return height(root);
    }

    private int height(TreeNode node) {
        if (node == null) {
            return -1;
        }
        return Math.max(height(node.left), height(node.right)) + 1;
    }

    public void printByPrefix(String prefix) {
        if (prefix == null) {
            return;
        }
        printByPrefix(root, prefix);
    }

    private void printByPrefix(TreeNode node, String prefix) {
        if (node == null) {
            return;
        }
        printByPrefix(node.left, prefix);
        if (node.contact.getName().startsWith(prefix)) {
            System.out.println(node.contact);
        }
        printByPrefix(node.right, prefix);
    }
}
