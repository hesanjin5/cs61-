import java.util.List;
import java.util.ArrayList; // import the ArrayList class
public class LinkedListDeque61B <T> implements Deque61B<T>{
    private int size;
    private static class Node<T> {
        T item;
        Node<T> next;
        Node<T> before;
        public Node(T input, Node<T> b, Node<T> n) {
            item = input;
            before = b;
            next = n;
        }
    }
    public LinkedListDeque61B() {
    Node<T> sentinel=new Node<>(null,null,null);
    sentinel.next=sentinel;
    sentinel.before=sentinel;
    size=0;
    }
    @Override
    public void addFirst(T x) {
        Node<T> first=new Node<>(x,sentinel,sentinel.next);
        sentinel.next.before=first;
        sentinel.next=first;
        size++;
    }
    @Override
    public void addLast(T x) {
        Node<T> last=new Node<>(x,sentinel.before,sentinel);
        sentinel.before.next=last;
        sentinel.before=last;
        size++;
    }
    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        for(Node<T> p = sentinel.next;p!=sentinel;p=p.next){
        returnList.add(p.item);
        }
        return returnList;
    }
    @Override
    public boolean isEmpty() {
        if (size==0){
            return true;
        }
        return false;
    }
    @Override
    public int size() {
       return size;
    }
    @Override
    public T removeFirst() {
        if (isEmpty()) {
        return null;
    }
        Node<T> temp=sentinel.next;
        sentinel.next.next.before=sentinel;
        sentinel.next=sentinel.next.next;
        size--;
        return temp;
    }
    @Override
    public T removeLast() {
        if (isEmpty()) {
        return null;
    }
        Node<T>temp=sentinel.before;
        sentinel.before.before.next=sentinel;
        sentinel.before=sentinel.before.before;
        size--;
        return temp.item;
    }
    @Override
    public T get(int index) {
        if(index>size-1||index<0){
            return null;
        }
        Node<T> p=sentinel.next;
        for(int i = index;i>=0;i--){
            p=p.next;
        }
        return p.item;
    }
    @Override
    public T getRecursive(int index) {
        if(index>size-1||index<0){
            return null;
        }
        Node<T> p=sentinel.next;
        
        return helper(p,index);
    }
    private T helper(Node<T> currentNode, int currentIndex){
            if (currentIndex==0){
                return currentNode.item;
            }
            return helper(currentNode.next,currentIndex-1);
        }




}
  