package mft.finance.exception;

public class PaymentNotFoundException extends RuntimeException {
    public PaymentNotFoundException(String message) {
        super(message);
    }

    public PaymentNotFoundException(Long id) {super("payment with this id : " + id + "Not Found");
    }
}
