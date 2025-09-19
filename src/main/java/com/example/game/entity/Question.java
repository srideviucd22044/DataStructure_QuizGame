package com.example.game.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String questionText;

    @Column(nullable = false)
    private String answer;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Hint> hints = new ArrayList<>();

    // Constructors
    public Question() {}

    public Question(String questionText, String answer) {
        this.questionText = questionText;
        this.answer = answer;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }

    public List<Hint> getHints() { return hints; }
    public void setHints(List<Hint> hints) { this.hints = hints; }

    public void addHint(Hint hint) {
        hints.add(hint);
        hint.setQuestion(this);
    }

    public void removeHint(Hint hint) {
        hints.remove(hint);
        hint.setQuestion(null);
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", questionText='" + questionText + '\'' +
                ", answer='" + answer + '\'' +
                '}';
    }
}
