public abstract class OrderProcessor {

    public abstract void process();
    public void validateOrder() {
        System.out.println("Validating the order..");
    }
}