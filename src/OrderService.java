public class OrderService {

    @LogExecutionTime
    public void placeOrder() throws InterruptedException {
        System.out.println("Processing order .... ");
        Thread.sleep(500);
        System.out.println("Order placed successfully");
    }

    public void normalMethod() {
        System.out.println("This is a normal method without annotation");
    }
}
