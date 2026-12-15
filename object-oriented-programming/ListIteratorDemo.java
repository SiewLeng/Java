import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {

    public static void forward(ListIterator<Integer> it) {
        // null => 0 => 1 => 2 => 3 => 4 => null 
        // cursor starts at null => 0
        while (it.hasNext()) {
            int nextIndex = it.nextIndex();
            Integer elem =  it.next();
            System.out.println("nextIndex: " + nextIndex + " nextElement: " + elem);
        }
    }

    public static void backward(ListIterator<Integer> it) {
        // null <= 0 <= 1 <= 2 <= 3 <= 4 <= null 
        // cursor starts at 4 <= null
        while (it.hasPrevious()) {
            int previousIndex = it.previousIndex();
            Integer elem =  it.previous();
            System.out.println("previousIndex: " + previousIndex + " previousElement: " + elem);
        }
    }

    public static void forwardAndRemove(ListIterator<Integer> it) {
        // null => 0 => 1 => 2 => 3 => 4 => null 
        // cursor starts at null => 0
        while (it.hasNext()) {
            Integer elem =  it.next();
            int nextIndexBefore = it.nextIndex();
            it.remove();
            int nextIndexAfter = it.nextIndex(); // nextIndex will be reduced by 1 !!
            System.out.println("elem remove: " + elem + " nextIndexBefore: " + nextIndexBefore + " nextIndexAfter: " + nextIndexAfter);
        }
    }

    public static void forwardAndAddtoEmptyList(ListIterator<Integer> it) {
        // null => null
        // null => 0 => null;
        // null => 0 => 1 => null;
        for (int i = 0; i < 2; i++) {
            int nextIndexBefore = it.nextIndex();
            it.add(i); // The element is inserted immediately before the element that would be returned by next(),
            int nextIndexAfter = it.nextIndex();
            System.out.println("elem add: " + i + " nextIndexBefore: " + nextIndexBefore + " nextIndexAfter: " + nextIndexAfter);
        }
    }

    public static void main(String[] args) {
        List<Integer> nums = new LinkedList<>();
        for (int i = 0; i <= 4; i++) {
            nums.add(i);
        }
        ListIterator<Integer> it = nums.listIterator();
        forward(it);
        backward(it);
        forwardAndRemove(it);
        forwardAndAddtoEmptyList(it);
        System.out.println(nums);
    }
    
}
