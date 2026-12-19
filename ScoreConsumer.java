/** Background consumer that removes submitted scores and processes them. */
public class ScoreConsumer implements Runnable {
    private final ScoreQueue queue;
    private final String consumerName;

    public ScoreConsumer(ScoreQueue queue, String consumerName) {
        this.queue = queue;
        this.consumerName = consumerName;
    }

    @Override
    public void run() {
        try {
            while (true) {
                ScoreRecord score = queue.take();
                if (score == null) break;
                System.out.println("[ " + consumerName + " ] processed: " + score);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(consumerName + " was interrupted.");
        }
    }
}
