
package com.farmer.repository;

import com.farmer.model.Feedback;

public class FeedbackRepository {

    private Feedback[] feedbacks = new Feedback[100];
    private int count = 0;

    public void addFeedback(Feedback feedback) {

        if (count < feedbacks.length) {
            feedbacks[count] = feedback;
            count++;
        } else {
            System.out.println("Feedback storage is full!");
        }
    }

    public Feedback findByRequestId(int requestId) {

        for (int i = 0; i < count; i++) {

            if (feedbacks[i].getRequestId() == requestId) {
                return feedbacks[i];
            }
        }

        return null;
    }

    public Feedback[] getAllFeedback() {
        return feedbacks;
    }

    public int getCount() {
        return count;
    }
}
