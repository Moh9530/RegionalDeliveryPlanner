package logistics;

import java.util.ArrayList;
import java.util.List;

public class HubTree {

    private static class TreeNode {
        Hub data;
        List<TreeNode> children;

        TreeNode(Hub data) {
            this.data = data;
            this.children = new ArrayList<>();
        }
    }

    private TreeNode root;

    public HubTree(Hub rootHub) {

        if (rootHub == null) {
            throw new IllegalArgumentException("Root cannot be null");
        }

        this.root = new TreeNode(rootHub);
    }

    public boolean addHub(String parentId, Hub newHub) {

        if (parentId == null || newHub == null) {
            return false;
        }

        if (searchHub(newHub.getHubId()) != null) {
            return false;
        }

        TreeNode parent = findNode(root, parentId);

        if (parent == null) {
            return false;
        }

        TreeNode newNode = new TreeNode(newHub);
        parent.children.add(newNode);

        return true;
    }

    private TreeNode findNode(TreeNode current, String hubId) {

        if (current == null) {
            return null;
        }

        if (current.data.getHubId().equals(hubId)) {
            return current;
        }

        for (TreeNode child : current.children) {

            TreeNode result = findNode(child, hubId);

            if (result != null) {
                return result;
            }
        }

        return null;
    }

    public Hub searchHub(String hubId) {

        if (hubId == null || hubId.trim().isEmpty()) {
            return null;
        }

        TreeNode result = findNode(root, hubId.trim());

        if (result == null) {
            return null;
        }

        return result.data;
    }

    public void displayTree() {

        if (root == null) {
            System.out.println("The tree is empty.");
            return;
        }

        displayNode(root, 0);
    }

    private void displayNode(TreeNode node, int level) {

        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }

        System.out.println(node.data);

        for (TreeNode child : node.children) {
            displayNode(child, level + 1);
        }
    }
}
