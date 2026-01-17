package gh2;
import java.util.Deque;
// TODO: maybe more imports
import deque.ArrayDeque61B;

//Note: This file will not compile until you complete the Deque61B implementations
public class GuitarString {
    /** Constants. Do not change. In case you're curious, the keyword final
     * means the values cannot be changed at runtime. We'll discuss this and
     * other topics in lecture on Friday. */
    private static final int SR = 44100;      // Sampling Rate
    private static final double DECAY = .996; // energy decay factor
    private ArrayDeque61B<Double> buffer;
    /* Buffer for storing sound data. */
    // TODO: uncomment the following line once you're ready to start this portion
    // private Deque61B<Double> buffer;

    /* Create a guitar string of the given frequency.  */
    public GuitarString(double frequency) {
        int capacity =  (int) Math.round(SR/frequency);
        buffer = new ArrayDeque61B<Double>();
        for(int i=0;i<capacity;i++){
            buffer.addFirst(0.0);
        }
    }


    /* Pluck the guitar string by replacing the buffer with white noise. */
    public void pluck() {
        int capacity=buffer.size();
        for(int i=0;i<capacity;i++){
            buffer.removeLast();
        }
        for(int i=0;i<capacity;i++){
            buffer.addLast(Math.random()-0.5);
        }
    }

    /* Advance the simulation one time step by performing one iteration of
     * the Karplus-Strong algorithm.
     */
    public void tic() {
        // TODO: Dequeue the front sample and enqueue a new sample that is
        //       the average of the two multiplied by the DECAY factor.
        //       **Do not call StdAudio.play().**
        double newdouble=((buffer.get(0)+buffer.get(1))/2.0)*DECAY;
        buffer.removeFirst();
        buffer.addLast(newdouble);
    }

    /* Return the double at the front of the buffer. */
    public double sample() {
        // TODO: Return the correct thing.
        return buffer.get(0);
    }
}
    // TODO: Remove all comments that say TODO when you're done.
