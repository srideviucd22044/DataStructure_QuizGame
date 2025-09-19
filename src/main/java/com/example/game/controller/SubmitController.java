package com.example.game.controller;

import com.example.game.dto.SubmitRequest;
import com.example.game.entity.Question;
import com.example.game.entity.Score;
import com.example.game.repository.QuestionRepository;
import com.example.game.repository.ScoreRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/submit")
@CrossOrigin(origins = "*")
public class SubmitController {

    private final QuestionRepository questionRepo;
    private final ScoreRepository scoreRepo;

    public SubmitController(QuestionRepository questionRepo, ScoreRepository scoreRepo) {
        this.questionRepo = questionRepo;
        this.scoreRepo = scoreRepo;
    }

    @PostMapping
    public String submit(@RequestBody SubmitRequest req) {
        Question q = questionRepo.findById(req.getQuestionId()).orElse(null);
        if(q == null) return "Invalid Question";

        boolean correct = q.getAnswer().equalsIgnoreCase(req.getAnswer().trim());
        Score score = scoreRepo.findByUserId(req.getUserId());
        if(score == null) {
            score = new Score();
            score.setUserId(req.getUserId());
            score.setScore(0);
        }
        if(correct) {
            score.setScore(score.getScore() + 1);
            scoreRepo.save(score);
            return "Correct! Your score: " + score.getScore();
        } else {
            scoreRepo.save(score);
            return "Wrong! Correct Answer: " + q.getAnswer();
        }
    }
}
