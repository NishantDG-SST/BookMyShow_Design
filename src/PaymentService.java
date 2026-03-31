public class PaymentService {
    public PaymentResult processPayment(String bookingId, double amount, PaymentMethod method) {
        String transactionId = IdGenerator.generateId(method.name() + "-");
        return new PaymentResult(true, transactionId);
    }
}
