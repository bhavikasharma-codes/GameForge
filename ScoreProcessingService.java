/**
 * Starts two background consumers. Game code acts as the producer by calling submit().
 */
public class ScoreProcessingService {
    private final ScoreQueue queue = new ScoreQueue(10);
    private final ScoreProducer producer = new ScoreProducer(queue);
    private final Thread consumerOne;
    private final Thread consumerTwo;

    public ScoreProcessingService() {
        consumerOne = new Thread(new ScoreConsumer(queue, "ScoreConsumer-1"));
        consumerTwo = new Thread(new ScoreConsumer(queue, "ScoreConsumer-2"));
        consumerOne.start();
        consumerTwo.start();
    }

    public void submit(ScoreRecord record) {
        try {
            producer.submit(record);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Score submission interrupted.");
        }
    }

    public void shutdown() {
        queue.close();
        try {
            consumerOne.join();
            consumerTwo.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
