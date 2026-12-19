import java.util.LinkedList;
import java.util.Queue;

/**
 * Bounded monitor-based queue.
 * All access to queue and closed is protected by this object's monitor.
 */
public class ScoreQueue {
    private final Queue<ScoreRecord> queue = new LinkedList<ScoreRecord>();
    private final int capacity;
    private boolean closed = false;

    public ScoreQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive.");
        this.capacity = capacity;
    }

    public synchronized void put(ScoreRecord score) throws InterruptedException {
        while (queue.size() == capacity && !closed) {
            wait(); // Guarded block: always re-check the condition in a while loop.
        }
        if (closed) throw new IllegalStateException("Score queue is closed.");
        queue.add(score);
        notify(); // Wake one waiting consumer after adding an item.
    }

    public synchronized ScoreRecord take() throws InterruptedException {
        while (queue.isEmpty() && !closed) {
            wait(); // Consumer waits while there is no score to process.
        }
        if (queue.isEmpty() && closed) return null;
        ScoreRecord score = queue.remove();
        notifyAll(); // Wake waiting producers because a slot has become free.
        return score;
    }

    public synchronized void close() {
        closed = true;
        notifyAll(); // Wake every waiting thread so it can finish safely.
    }

    public synchronized int size() { return queue.size(); }
}
