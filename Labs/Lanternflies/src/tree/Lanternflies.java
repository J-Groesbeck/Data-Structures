package tree;

import java.util.concurrent.Flow;

import edu.rutgers.cs112.BST.BSTNode;

/**
 * The Lanternflies class implements a binary search tree (BST) to manage Flower
 * nodes.
 * It provides methods to add flowers based on their heat signatures and remove
 * lanternflies
 * using Hibbard deletion.
 *
 * @author Ayla Muminovic
 * @author Christian Parra
 */
public class Lanternflies {

    private BSTNode<Flower> root;

    /**
     * Here you will create a flower node from a given heat signature.
     * A flower node has the int heatSignature and Bug type.
     * 
     * Then, you will insert the flower node into the BST based on the heat
     * signature value.
     * 
     * @param heatSignature
     */
    public void add(int heatSignature) {
        // WRITE YOUR CODE HERE
        Flower f = new Flower(heatSignature, Bug.fromTemp(heatSignature));
        BSTNode<Flower> newNode = new BSTNode<Flower>(f);
        if (root == null) {
            root = newNode;
            return;
        }
        BSTNode<Flower> ptr = root;
        while (ptr != null) {
            if (newNode.getData().getHeatSignature() < ptr.getData().getHeatSignature()) {
                if (ptr.getLeft() != null) {
                    ptr = ptr.getLeft();
                } else {
                    ptr.setLeft(newNode);
                    return;
                }
            } else if (newNode.getData().getHeatSignature() > ptr.getData().getHeatSignature()) {
                if (ptr.getRight() != null) {
                    ptr = ptr.getRight();
                } else {
                    ptr.setRight(newNode);
                    return;
                }
            } else {
                return;
            }
        }
    }

    /**
     * This method is provided to you.
     * This calls your remove() method to remove
     * the given heat signature, using Hibbard deletion for BSTs.
     * 
     * @param heatSignature the heat signature value to be deleted.
     */
    public void remove(int heatSignature) {
        // DO NOT EDIT
        root = remove(root, heatSignature);
    }

    /**
     * Here you will delete the flower node that holds a specific heat signature.
     * 
     * @param BSTNode<Flower> the current flower node being evaluated.
     * @param heatSignature   the heat signature value to be deleted.
     * @return the updated root node.
     */
    public BSTNode<Flower> remove(BSTNode<Flower> curr, int heatSignature) {
        // WRITE YOUR CODE HERE
        if (curr == null) {
            return null;
        } else if (curr.getData().getHeatSignature() > heatSignature){
            curr.setLeft(remove(curr.getLeft(), heatSignature));
        } else if (curr.getData().getHeatSignature() < heatSignature){
            curr.setRight(remove(curr.getRight(), heatSignature));
        } else {
            if (curr.getLeft() == null && curr.getRight() == null) {
                return null;
            } else if (curr.getLeft() == null) {
                return curr.getRight();
            } else if (curr.getRight() == null) {
                return curr.getLeft();
            } else {
                BSTNode<Flower> ptr = findMin(curr.getRight());
                BSTNode<Flower> temp = new BSTNode<Flower>(ptr.getData());
                curr.setRight(remove(curr.getRight(), temp.getData().getHeatSignature()));
                temp.setLeft(curr.getLeft());
                temp.setRight(curr.getRight());
                return temp;
            }
        }
        return curr;
    }

    /**
     * This method is provided for you.
     * Helper method to find the minimum node of a tree
     * 
     * @param BSTNode<Flower> the current flower node being evaluated.
     * @return minimum nude of a tree.
     */
    private BSTNode<Flower> findMin(BSTNode<Flower> curr) {
        // DO NOT EDIT
        while (curr != null && curr.getLeft() != null) {
            curr = curr.getLeft();
        }
        return curr;
    }

    /**
     * This method is provided for you, do not edit it.
     * 
     * @return the root node of this BST.
     */
    public BSTNode<Flower> getRoot() {
        // DO NOT EDIT
        return root;
    }

}