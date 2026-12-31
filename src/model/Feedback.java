package model;

public class Feedback {

    private int feedbackId;
    private int bookingId;
    private int customerId;

    private int rating;

    private String comments;

    public Feedback() {
    }

    public Feedback(int feedbackId, int bookingId,
                    int customerId, int rating,
                    String comments) {

        this.feedbackId = feedbackId;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.rating = rating;
        this.comments = comments;
    }

    public int getFeedbackId() { return feedbackId; }
    public void setFeedbackId(int feedbackId) { this.feedbackId = feedbackId; }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}