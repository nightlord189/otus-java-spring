package ru.otus.hw.service;

import org.springframework.stereotype.Component;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;

@Component
public class QuestionConverterImpl implements QuestionConverter {

    @Override
    public String convertToString(Question question) {
        var result = new StringBuilder(question.text());
        int number = 1;
        for (Answer answer : question.answers()) {
            result.append("\n  ").append(number).append(") ").append(answer.text());
            number++;
        }
        return result.toString();
    }
}
