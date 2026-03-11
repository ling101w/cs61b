package deque;
import java.util.ArrayList;
import java.util.List;

public class LinkedListDeque61B<T> implements Deque61B<T> {
    private Node sentinel ;
    private int size ;

    public  LinkedListDeque61B(){
        sentinel = new Node(null, null, null);
        sentinel.setNext(sentinel);
        sentinel.setPrev(sentinel);
        size = 0;
    }


    private class Node {
        private Node prev;
        private Node next;
        private T item;

        Node(Node prev, Node next, T item) {
            this.prev = prev;
            this.next = next;
            this.item = item;
        }

        public Node getPrev() {
            return prev;
        }

        public void setPrev(Node prev) {
            this.prev = prev;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        public T getItem() {
            return item;
        }

        public void setItem(T item) {
            this.item = item;
        }
    }
    @Override
    public void addFirst(T x) {
        Node first = sentinel.getNext();
        Node newNode = new Node(sentinel, first, x);
        first.setPrev(newNode);
        sentinel.setNext(newNode);
        size += 1;
    }

    @Override
    public void addLast(T x) {
        Node last = sentinel.getPrev();
        Node newNode = new Node(last, sentinel, x);
        last.setNext(newNode);
        sentinel.setPrev(newNode);
        size += 1;
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        Node p = sentinel.getNext();
        while (p != sentinel) {
            returnList.add(p.getItem());
            p = p.getNext();
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (!isEmpty()) {
            T res = sentinel.getNext().getItem();
            sentinel.getNext().getNext().setPrev(sentinel);
            sentinel.setNext(sentinel.getNext().getNext());
            size--;
            return res;
        }
        return null;
    }

    @Override
    public T removeLast() {
        if (!isEmpty()) {
            T res = sentinel.getPrev().getItem();
            sentinel.getPrev().getPrev().setNext(sentinel);
            sentinel.setPrev(sentinel.getPrev().getPrev());
            size--;
            return res;
        }
        return null;    }

    @Override
    public T get(int index) {
        if(index >= size || index < 0){
            return null;
        }
        Node p = sentinel.getNext();
        for(int i = 0;i < index;i++){
            p = p.getNext();
        }
        return p.item;
    }

    @Override
    public T getRecursive(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        return getRecursiveHelper(sentinel.getNext(), index);
    }

    private T getRecursiveHelper(Node p, int index) {
        if (index == 0) {
            return p.item;
        }
        return getRecursiveHelper(p.getNext(), index - 1);
    }
}
