package com.example.game.controller;

import com.example.game.dto.QuestionDTO;
import com.example.game.entity.Hint;
import com.example.game.entity.Question;
import com.example.game.repository.QuestionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    private final QuestionRepository questionRepository;

    public QuestionController(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @GetMapping("/random")
    public QuestionDTO random() {
        Question q = questionRepository.findRandom(); // or choose random as before
        if (q == null) return null;
        QuestionDTO dto = new QuestionDTO();
        dto.setId(q.getId());
        dto.setQuestionText(q.getQuestionText()); // or getDescription depending on your field name

        // text hints
        dto.setHints(q.getHints().stream()
                      .map(Hint::getHintText)
                      .collect(Collectors.toList()));

        dto.setHintImages(q.getHints().stream()
                  .map(Hint::getHintImage)
                  .filter(Objects::nonNull)  // remove nulls
                  .distinct()                // remove duplicates
                  .collect(Collectors.toList()));

        return dto;
    }
}
