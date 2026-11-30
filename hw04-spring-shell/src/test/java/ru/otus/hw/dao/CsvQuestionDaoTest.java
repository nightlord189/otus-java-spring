package ru.otus.hw.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ru.otus.hw.config.TestFileNameProvider;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;
import ru.otus.hw.exceptions.QuestionReadException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@DisplayName("CsvQuestionDao")
@SpringBootTest(classes = CsvQuestionDao.class)
class CsvQuestionDaoTest {

    @MockitoBean
    private TestFileNameProvider fileNameProvider;

    @Autowired
    private CsvQuestionDao questionDao;

    @DisplayName("should read questions with answers from csv file")
    @Test
    void shouldReadQuestionsFromFile() {
        when(fileNameProvider.getTestFileName()).thenReturn("test-questions.csv");

        var questions = questionDao.findAll();

        assertThat(questions).containsExactly(
                new Question("Is it a test?", List.of(new Answer("Yes", true), new Answer("No", false))),
                new Question("How many answers are here?",
                        List.of(new Answer("One", false), new Answer("Two", false), new Answer("Three", true))));
    }

    @DisplayName("should throw QuestionReadException when file does not exist")
    @Test
    void shouldThrowExceptionWhenFileNotFound() {
        when(fileNameProvider.getTestFileName()).thenReturn("no-such-file.csv");

        assertThatThrownBy(() -> questionDao.findAll()).isInstanceOf(QuestionReadException.class);
    }
}
