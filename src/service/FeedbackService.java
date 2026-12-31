package service;

import dao.FeedbackDAO;
import model.Feedback;

public class FeedbackService {

    public boolean submitFeedback(int bookingId,
                                  int customerId,
                                  int rating,
                                  String comments) {

        Feedback feedback = new Feedback();

        feedback.setBookingId(bookingId);
        feedback.setCustomerId(customerId);
        feedback.setRating(rating);
        feedback.setComments(comments);

        FeedbackDAO dao = new FeedbackDAO();

        return dao.addFeedback(feedback);

    }

}