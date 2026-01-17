package deque;

import java.util.List;

import org.w3c.dom.Node;

public class LinkedListDeque61B<T> implements Deque61B<T> {
    private class LinkedListDeque61BIterator {
    private int wizPos;
    private Node<T> position;
    public LinkedListDeque61BIterator() {
        wizPos = 0;
        position = sentinel.next;
    }

    public boolean hasNext() {
        return wizPos < size;
        
    }

    public T next() {
        T returnItem = position.item;
        wizPos += 1;
        position = position.next;
        return returnItem;
    }
}

    @Override
    public void addFirst(T x) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addFirst'");
    }

    @Override
    public void addLast(T x) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addLast'");
    }

    @Override
    public List<T> toList() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toList'");
    }

    @Override
    public boolean isEmpty() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isEmpty'");
    }

    @Override
    public int size() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'size'");
    }

    @Override
    public T removeFirst() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeFirst'");
    }

    @Override
    public T removeLast() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeLast'");
    }

    @Override
    public T get(int index) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get'");
    }

    @Override
    public T getRecursive(int index) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getRecursive'");
    }
    @Override
        public boolean equals(Object obj) {
            
            if(obj instanceof LinkedListDeque61B<?>){
               if (this.size()==obj.size()){
                for(int i = 0;i<this.size();i++){
                    if (!this.get(i).equals(obj.get(i))) {
                        return false;
                    }
                    
                    return true;
                }
               }
            }
            return false;
        }
}
