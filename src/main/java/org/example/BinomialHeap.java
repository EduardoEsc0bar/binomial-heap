package org.example;

import java.util.Map;

public class BinomialHeap {
    private Node head;
    private Map<Integer, Node> keyMap;

    public BinomialHeap() {
        this.head = null;
    }

    public Node FindMinKeyNode() {
        Node minNode = null;
        Node curr = head;
        int minKey = Integer.MAX_VALUE;

        while (curr != null) {
            if (curr.key < minKey) {
                minKey = curr.key;
                minNode = curr;
            }
            curr = curr.rightSibling;
        }
        return minNode;
    } // end of FindMinKeyNode

    public Node MergeRootLists(Node head1, Node head2) {
        Node mergedHead;
        Node mergedTail;

        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }

        if (head1.degree <= head2.degree) {
            mergedHead = head1;
            head1 = head1.rightSibling;
        } else {
            mergedHead = head2;
            head2 = head2.rightSibling;
        }

        mergedTail = mergedHead;

        while (head1 != null && head2 != null) {
            if (head1.degree <= head2.degree) {
                mergedTail.rightSibling = head1;
                head1 = head1.rightSibling;
            } else {
                mergedTail.rightSibling = head2;
                head2 = head2.rightSibling;
            }
            mergedTail = mergedTail.rightSibling;
        }

        if (head1 != null) {
            mergedTail.rightSibling = head1;
        } else {
            mergedTail.rightSibling = head2;
        }

        return mergedHead;
    }// end of MergeRootLists

    public void Union(Node otherHead) {
        Node mergedHead = MergeRootLists(head, otherHead);

        if (mergedHead == null) {
            return;
        }

        Node previous = null;
        Node curr = mergedHead;
        Node next = curr.rightSibling;

        while (next != null) {
            if ((curr.degree != next.degree) ||
                    ((next.rightSibling != null) &&
                            (next.rightSibling.degree == curr.degree))) {
                previous = curr;
                curr = next;
            } else {
                if (curr.key <= next.key) {
                    curr.rightSibling = next.rightSibling;
                    curr.LinkTree(next);
                } else {
                    if (previous == null) { mergedHead = next;
                    } else { previous.rightSibling = next; }

                    curr.rightSibling = next.rightSibling;
                    next.LinkTree(curr);
                    curr = next;
                }
                next = curr.rightSibling;
            }
            head = mergedHead;
        }//end of while loop
    }//end of Union

    public void Insert(int key) {
        BinomialHeap tempBinomialHeap = new BinomialHeap();
        tempBinomialHeap.head = new Node(key);
        keyMap.put(key, tempBinomialHeap.head);
        Union(tempBinomialHeap.head);
    }

    public int ExtractMin() {
        Node minNode = head;
        Node minPrevNode = null;
        Node curr = head;
        Node prev = null;
        int minKey = curr.key;

        while (curr != null) {
            if (curr.key < minKey) {
                minKey = curr.key;
                minNode = curr;
                minPrevNode = prev;
            }
            prev = curr;
            curr = curr.rightSibling;
        }

        if (minPrevNode == null) {
            head = minNode.rightSibling;
        } else {
            minPrevNode.rightSibling = minNode.rightSibling;
        }

        keyMap.remove(minKey);
        Node child = minNode.leftChild;
        Node prevChild = null;
        while (child != null) {
            Node next = child.rightSibling;
            child.rightSibling = prevChild;
            child.parent = null;
            prevChild = child;
            child = next;
        }

        Union(prevChild);
        return minNode.key;
    }// end of ExtractMin

    public void Swap(int key1, int key2) {
        int tempKey;
        Node node1;
        Node node2;

        node1 = keyMap.get(key1);
        node2 = keyMap.get(key2);

        tempKey = node1.key;
        node1.key = node2.key;
        node2.key = tempKey;

        keyMap.put(key1, node1);
        keyMap.put(key2, node2);
    }// end of Swap

    public void DecreaseKey(Node node, int newKey) {
        if (newKey > node.key) {
            System.out.println("New key must be greater");
            return;
        }
        keyMap.remove(node.key);
        node.key = newKey;
        keyMap.put(newKey, node);

        Node curr = node;
        Node currParent = curr.parent;

        while ((currParent != null) && (curr.key < currParent.key)) {
            Swap(curr.key, currParent.key);
            curr = currParent;
            currParent = currParent.parent;
        }
    }//end of DecreaseKey

    public void Delete(Node node) {
        DecreaseKey(node, Integer.MIN_VALUE);
        ExtractMin();
    }



}


