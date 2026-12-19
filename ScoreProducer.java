/**
 * Producer role in the producer-consumer pattern.
 * GameForge calls submit() whenever a player finishes a game.
 */
public class ScoreProducer {
    private final ScoreQueue queue;

    public ScoreProducer(ScoreQueue queue) {
        this.queue = queue;
    }

    public void submit(ScoreRecord record) throws InterruptedException {
        queue.put(record);
        System.out.println("[ScoreProducer] queued score: " + record);
    }
}
