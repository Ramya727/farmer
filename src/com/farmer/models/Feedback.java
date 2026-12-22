
package com.farmer.model;

public class Feedback {

    private int feedbackId;
    private int requestId;
    private int farmerId;
    private int providerId;
    private int rating;
    private String comment;

    public Feedback(int feedbackId, int requestId,
                    int farmerId, int providerId,
                    int rating, String comment) {

        this.feedbackId = feedbackId;
        this.requestId = requestId;
        this.farmerId = farmerId;
        this.providerId = providerId;
        this.rating = rating;
        this.comment = comment;
    }

    public int getFeedbackId() {
        return feedbackId;
    }

    public int getRequestId() {
        return requestId;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public int getProviderId() {
        return providerId;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }
}

