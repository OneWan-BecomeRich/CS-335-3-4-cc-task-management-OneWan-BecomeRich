package edu.ensign.cs335.careerconnection.structure.list;

/**
 * Node class.  This defines the separate elements linked together in the SinglyLinkedList
 * @param <T>
 */
public final class Node<T> {

    /**
     * The data instance contained in the node.
     */
    private T data;
    /**
     * The node being pointed to next.
     */
    private Node<T> next;

    /**
     * Argumented constructor.
     * @param dataIn The data of type T to contain in the node.
     */
    Node(final T dataIn) {
        this.data = dataIn;
        this.next = null;
    }

    public T getData() {
        return data;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setNext(final Node<T> nextIn) {
        this.next = nextIn;
    }
}
