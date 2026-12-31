package service;

import dao.PaymentDAO;
import model.Payment;

public class PaymentService {

    public boolean makePayment(int bookingId,
                               double amount,
                               String mode) {

        Payment payment = new Payment();

        payment.setBookingId(bookingId);
        payment.setAmount(amount);
        payment.setPaymentMode(mode);
        payment.setPaymentStatus("SUCCESS");

        PaymentDAO dao = new PaymentDAO();

        return dao.addPayment(payment);

    }

}