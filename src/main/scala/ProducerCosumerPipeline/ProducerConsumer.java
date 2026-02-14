package ProducerCosumerPipeline;

public class ProducerConsumer {

    // Producer method: generates an integer
    public static int produce() {
        return 42;
    }

    // Consumer method: consumes an integer by printing it
    public static void consume(int value) {
        System.out.println("Consumed value: " + value);
    }

    public static void main(String[] args) {
        int data = produce();   // Producer generates value
        consume(data);          // Consumer uses the value
    }
}
