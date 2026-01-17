package deque;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.lang.Math;
import org.w3c.dom.Node;

public class ArrayDeque61B<T> implements Deque61B<T> {

    @Override
    public Iterator<T> iterator() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'iterator'");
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
    private class ArrayDeque61BIterator {
    private int wizPos;
    
    public ArrayDeque61BIterator() {
        wizPos = 0;
        
    }

    public boolean hasNext() {
        return wizPos < size;
        
    }

    public T next() {
        T returnItem = get(wizPos);
        wizPos += 1;
        
        return returnItem;
    }
    
    @Override
        public boolean equals(Object obj) {
            
            if(obj instanceof ArrayDeque61B<?>){
               if (this.size()==obj.size()){
                for(int i = 0;i<this.size();i++){
                    if (!this.get(i).equals(obj.get(i))) {
                        return false;
                    }
                    if(i==this.size()-1){
                        return true;
                    }
                }
               }
            }
            return false;
        }
}

}
