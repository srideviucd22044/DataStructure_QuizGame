package com.example.game.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hints")
public class Hint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hint_text", nullable = false)
    private String hintText;

    @Column(name = "hint_image")
    private String hintImage;         // <-- new

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    public Hint() {}
    public Hint(String hintText, String hintImage) {
        this.hintText = hintText;
        this.hintImage = hintImage;
    }

    // getters & setters
    public Long getId() { return id; }
    public String getHintText() { return hintText; }
    public void setHintText(String hintText) { this.hintText = hintText; }
    public String getHintImage() { return hintImage; }
    public void setHintImage(String hintImage) { this.hintImage = hintImage; }
    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }
}
