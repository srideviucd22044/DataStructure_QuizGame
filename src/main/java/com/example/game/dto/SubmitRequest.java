package com.example.game.dto;

public class SubmitRequest {

    private String userId;
    private Long questionId;
    private String answer;

    // Constructors
    public SubmitRequest() {}

    public SubmitRequest(String userId, Long questionId, String answer) {
        this.userId = userId;
        this.questionId = questionId;
        this.answer = answer;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }

    @Override
    public String toString() {
        return "SubmitRequest{" +
                "userId='" + userId + '\'' +
                ", questionId=" + questionId +
                ", answer='" + answer + '\'' +
                '}';
    }
}
