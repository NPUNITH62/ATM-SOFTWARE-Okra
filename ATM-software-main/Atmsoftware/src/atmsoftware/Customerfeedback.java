public class CustomerFeedback {
    private String feedbackMessage;
    
    public CustomerFeedback(String message) {
        this.feedbackMessage = message;
    }
    
    public String getFeedbackMessage() {
        return feedbackMessage;
    }

    public void setFeedbackMessage(String message) {
        this.feedbackMessage = message;
    }

    @Override
    public String toString() {
        return "Feedback: " + feedbackMessage;
    }
}
