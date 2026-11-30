package ru.otus.hw.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;
import ru.otus.hw.domain.Student;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@DisplayName("TestServiceImpl")
class TestServiceImplTest {

    private LocalizedIOService ioService;

    private QuestionDao questionDao;

    private TestServiceImpl testService;

    @BeforeEach
    void setUp() {
        ioService = mock(LocalizedIOService.class);
        questionDao = mock(QuestionDao.class);
        testService = new TestServiceImpl(ioService, questionDao, mock(QuestionConverter.class));
    }

    @DisplayName("should count only right answers of the student")
    @Test
    void shouldCountRightAnswers() {
        var firstQuestion = new Question("First?", List.of(new Answer("Yes", true), new Answer("No", false)));
        var secondQuestion = new Question("Second?", List.of(new Answer("Yes", false), new Answer("No", true)));
        var student = new Student("Ivan", "Ivanov");
        when(questionDao.findAll()).thenReturn(List.of(firstQuestion, secondQuestion));
        when(ioService.readIntForRangeWithPromptLocalized(eq(1), anyInt(), anyString(), anyString())).thenReturn(1);

        var testResult = testService.executeTestFor(student);

        assertThat(testResult.getStudent()).isEqualTo(student);
        assertThat(testResult.getAnsweredQuestions()).containsExactly(firstQuestion, secondQuestion);
        assertThat(testResult.getRightAnswersCount()).isEqualTo(1);
    }
}
