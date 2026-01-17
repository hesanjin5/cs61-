import java.util.ArrayList;
import java.util.List;
import java.lang.Math;
public class ArrayDeque61B<T> implements Deque61B<T>{
    private int size;
    private int nextFirst;
    private int nextLast;
    private T[] Arraystored ;
    @Override
    public void addFirst(T x) {
        if (size==Arraystored.length) {
            resize(Arraystored.length*2);
        }
  
        size++;
        Arraystored[nextFirst]=x;
        nextFirst=Math.floorMod(nextFirst-1, Arraystored.length);
    }

    @Override
    public void addLast(T x) {
        if (size==Arraystored.length) {
            resize(Arraystored.length*2);
        }
        
        size++;
        Arraystored[nextLast]=x;
        nextLast=Math.floorMod(nextFirst+1, Arraystored.length);
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        int current = Math.floorMod(nextFirst + 1, Arraystored.length);

    // 2. 循环 size 次
    for (int i = 0; i < size; i++) {
        // 3. 添加当前元素
        returnList.add(Arraystored[current]);
        // 4. 移动到下一个元素的物理索引
        current = Math.floorMod(current + 1, Arraystored.length);
    }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        if (size==0) {
            return true;
        }else{
            return false;
        }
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
        
        T temp;
        temp=Arraystored[Math.floorMod(nextFirst+1,Arraystored.length)];
        nextFirst=Math.floorMod(nextFirst+1,Arraystored.length);
        size--;
        // 你的代码
     if (Arraystored.length >= 16 && (double) size / Arraystored.length < 0.25) {
        resize(Arraystored.length / 2);
    }
        return temp;
    }

    @Override
    public T removeLast() {
       if (isEmpty()) {
        return null;
    }
        
        T temp;
        temp=Arraystored[Math.floorMod(nextLast-1,Arraystored.length)];
        nextFirst=Math.floorMod(nextLast-1,Arraystored.length);
        size--;
        // 你的代码
     if (Arraystored.length >= 16 && (double) size / Arraystored.length < 0.25) {
        resize(Arraystored.length / 2);
    }
    
        return temp;
    }

    @Override
    public T get(int index) {
        if(index<0||index>size){
            return null;
        }
        return Arraystored[Math.floorMod(index+nextFirst+1,Arraystored.length)];
    }

    @Override
    public T getRecursive(int index) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getRecursive'");
    }
    /*public void resize() {
        T[] temp = (T[]) new Object[Arraystored.length*2];
        for(int i = nextFirst+1;i<Arraystored.length;i++){
            temp[Arraystored.length+i]=Arraystored[i];
        }
        for(int i = 0;i<nextLast;i++){
            temp[i]=Arraystored[i];
        }
        nextFirst=nextFirst+Arraystored.length;
        Arraystored=temp;
    }
         */
        // 建议让 resize 方法接收一个新的容量参数，这样扩容和缩容可以共用
private void resize(int capacity) {
    // 1. 创建一个更大/更小的新数组
    T[] temp = (T[]) new Object[capacity];

    // 2. 找到旧数组中第一个元素的物理索引
    int current = Math.floorMod(nextFirst + 1, Arraystored.length);

    // 3. 循环 size 次，将元素从旧数组拷贝到新数组
    //    这是最关键的一步：“拉直”队列
    for (int i = 0; i < size; i++) {
        temp[i] = Arraystored[current];
        current = Math.floorMod(current + 1, Arraystored.length); // 移动到旧数组的下一个元素
    }

    // 4. 将实例变量指向新数组
    Arraystored = temp;

    // 5. 重置头尾指针
    //    现在所有元素都在新数组的 [0, size-1] 区间
    nextFirst = capacity - 1; // 新的 nextFirst 指向新数组的末尾
    nextLast = size;         // 新的 nextLast 指向最后一个元素的下一个位置
}
    public ArrayDeque61B() {
        T[] Arraystored = (T[]) new Object[8];
        size=0;
        nextFirst=3;
        nextLast=4;
        
    }
}
