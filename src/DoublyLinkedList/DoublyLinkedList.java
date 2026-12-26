
package DoublyLinkedList;

public class DoublyLinkedList<E> {
    private Node<E> header;
    private Node<E> trailer;
    private int size=0;

    public DoublyLinkedList() {
        header=new Node(null,null,null);
        trailer=new Node(header,null,null);
        header.setNext(trailer);
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size()==0;
    }
    public E getFirst(){
        if (isEmpty())return null;
        return header.getNext().getData();
    }
    public E getLast(){
        if (isEmpty())return null;
        return trailer.getPrev().getData();
    }

    class Node<E>{
        private Node<E> prev;
        private E data;
        private Node<E> next;

        public Node(Node<E> prev, E data, Node<E> next) {
            this.prev = prev;
            this.data = data;
            this.next = next;
        }

        public Node<E> getPrev() {
            return prev;
        }

        public void setPrev(Node<E> prev) {
            this.prev = prev;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }
    public void addBetween(E data, Node<E> pred, Node<E> succ) {
        Node<E> newest = new Node<>(pred, data, succ);
        pred.setNext(newest);
        succ.setPrev(newest);
        size++;
    }

    public void addFirst(E data) {
        addBetween(data, header, header.getNext());
    }

    public void addLast(E data) {
        addBetween(data, trailer.getPrev(), trailer);
    }

    public E remove(Node<E> node) {
        Node<E> pred = node.getPrev();
        Node<E> succ = node.getNext();
        pred.setNext(succ);
        succ.setPrev(pred);
        size--;
        return node.getData();
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        return remove(header.getNext());
    }

    public E removeLast() {
        if (isEmpty()) return null;
        return remove(trailer.getPrev());
    }

    public void display() {
        Node<E> current = header.getNext();
        while (current != trailer) {
            System.out.print(current.getData() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
}