package edu.ensign.cs335.careerconnection.structure.list;

/**
 * Name: Wan
 * Class: CS335
 * A final SinglyLinkedList implementation that is not designed for subclassing.
 * @param <T> The type of elements stored in the list.
 *     TODO Add a description here...
 */
public final class SinglyLinkedListImpl<T> implements SinglyLinkedList<T> {
    /**
     * A private static Node class to hold data and a pointer to the next Node.
     *
     * @param <E> the type of element stored in this node
     */
    private static final class Node<E> {
        /**
         * The data stored in this node (can be null).
         */
        private final E data;
        /**
         * The reference to the next node in the list (null if none).
         */
        private Node<E> next;
        /**
         * Constructs a Node with the specified data.
         *
         * @param inputData the data to store in the node
         */
        private Node(final E inputData) {
            this.data = inputData;
            this.next = null;
        }
    }

    /**
     * The head (first node) of the singly linked list.
     */
    private Node<T> head;
    /**
     * The total number of nodes in the list (including null-data nodes).
     */
    private int size;
    /**
     * The count of non-null data nodes in the list.
     */
    private int count;

    /**
     * Constructs an empty SinglyLinkedListImpl.
     */
    public SinglyLinkedListImpl() {
        this.head = null;
        this.size = 0;
        this.count = 0;
    }


    /**
     * Gets the total number of nodes in the list.
     *
     * @return the size of the list
     */
    @Override
    public int getSize() {
        // TODO Implement this method.
        return size;
    }

    /**
     * Gets the number of nodes whose data is non-null.
     *
     * @return the count of non-null data nodes
     */
    @Override
    public int getCount() {
        // TODO Implement this method.
        return count;
    }

    /**
     * Determines if the list is empty.
     *
     * @return true if the list is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        // TODO Implement this method.
        return head == null;
    }

    /**
     * Inserts a new node with the given data at the tail (end) of the list.
     *
     * @param data the data to insert at the tail
     */
    @Override
    public void insertTail(final T data) {
        // TODO Implement this method.
        final Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            // NeedBraces fix: always use braces
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
        // snippet from insertTail
        if (data != null) {
            count++;
        }
    }

    /**
     * Inserts a new node with the given data at the specified index.
     * If {@code index} is greater than the current size, this method
     * auto-expands the list with null-data nodes up to {@code index - 1}.
     *
     * @param data  the data to insert
     * @param index the position at which to insert
     * @throws IllegalStateException if {@code index} is negative
     */
    @Override
    public void insertNth(final T data, final int index) {
        // TODO Implement this method.
        if (index < 0) {
            throw new IllegalStateException("The index is outside the possibilities of the SinglyLinkedList.");
        }

        // If index is larger than current size, auto-expand with nulls
        // NeedBraces fix: while statements also get braces
        while (this.size < index) {
            insertTail(null); // This increments size, and if data != null, increments count
        }

        // Now size >= index
        // If we’re inserting at the head (index == 0)
        if (index == 0) {
            insertHead(data);
            return;
        }
        // If inserting exactly at tail (index == size)
        if (index == this.size) {
            insertTail(data);
            return;
        }


        // Otherwise, index is between 0..(size-1), so insert in the middle
        Node<T> newNode = new Node<>(data);
        Node<T> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;

        size++;
        if (data != null) {
            count++;
        }

    }

    /**
     * Inserts a new node with the given data at the head (start) of the list.
     *
     * @param data the data to insert at the head
     */
    @Override
    public void insertHead(final T data) {
        // TODO Implement this method.
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
        if (data != null) {
            count++;
        }
    }

    /**
     * Checks if this list contains a node whose data equals the specified data.
     *
     * @param data the data to search for (can be null)
     * @return true if at least one node's data matches, false otherwise
     */
    @Override
    public boolean contains(final T data) {
        // TODO Implement this method.
        Node<T> current = head;
        while (current != null) {
            if ((current.data == null && data == null) || (current.data != null && current.data.equals(data))) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns the data at the specified index without removing the node.
     *
     * @param index the zero-based index
     * @return the data of the node at the given index
     * @throws IndexOutOfBoundsException if index is out of [0..size-1]
     */
    @Override
    public T getNth(final int index) {
        // TODO Implement this method.
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("The index is outside the possibilities of the SinglyLinkedList.");
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Deletes the tail node from the list.
     *
     * @return true if deletion happened, false if the list was empty
     */
    @Override
    public boolean deleteTail() {
        // TODO Implement this method.
        if (head == null) {
            // Per test, should return false, not throw
            return false;
        }
        // If list has only one node
        if (head.next == null) {
            head = null;
            size--;
            count--;
            return true;
        }
        // Otherwise find the second-to-last node
        Node<T> current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        size--;
        count--;
        return true;
    }

    /**
     * Deletes the head node from the list.
     *
     * @return true if successfully deleted, otherwise throws exception if empty
     * @throws IllegalStateException if the list is empty
     */
    @Override
    public boolean deleteHead() {
        // TODO Implement this method.
        if (head == null) {
            throw new IllegalStateException("Cannot delete the head node when no head node exists.");
        }

        head = head.next;
        size--;
        count--;
        return true;
    }

    /**
     * Deletes the node at the specified index.
     *
     * @param index the zero-based index of the node to delete
     * @return true if deletion happened
     * @throws IllegalStateException if index is out of range
     */
    @Override
    public boolean deleteNth(final int index) {
        // TODO Implement this method.
        if (index < 0 || index >= size) {
            throw new IllegalStateException("No Node exists at provided index to delete.");
        }

        if (index == 0) {
            return deleteTail();
        }

        Node<T> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        current.next = current.next.next;
        size--;
        count--;
        return true;
    }

    /**
     * Returns a string representation of this list.
     *
     * @return either "The SinglyLinkedList instance is empty." if no nodes,
     *         or each node's data (or "NULL") separated by " -> "
     */
    @Override
    public String toString() {
        // TODO Implement this method.
        if (head == null) {
            return "The SinglyLinkedList instance is empty.";
        }
        final StringBuilder sb = new StringBuilder();
        Node<T> current = head;
        while (current != null) {
            if (current.data == null) {
                sb.append("NULL");
            } else {
                sb.append(current.data);
            }
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        return sb.toString();
    }

    /**
     * Clears all elements from this list, setting it to an empty state.
     */
    @Override
    public void clear() {
        // TODO Implement this method.
        head = null;
        size = 0;
        count = 0;
    }
}
