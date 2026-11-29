package ru.otus.hw.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;

import java.util.List;

import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@DisplayName("TestServiceImpl")
class TestServiceImplTest {

    private IOService ioService;

    private QuestionDao questionDao;

    private QuestionConverter questionConverter;

    private TestServiceImpl testService;

    @BeforeEach
    void setUp() {
        ioService = mock(IOService.class);
        questionDao = mock(QuestionDao.class);
        questionConverter = mock(QuestionConverter.class);
        testService = new TestServiceImpl(ioService, questionDao, questionConverter);
    }

    @DisplayName("should print all questions from dao in their original order")
    @Test
    void shouldPrintAllQuestionsInOriginalOrder() {
        var firstQuestion = new Question("First?", List.of(new Answer("Yes", true), new Answer("No", false)));
        var secondQuestion = new Question("Second?", List.of(new Answer("Maybe", true)));
        when(questionDao.findAll()).thenReturn(List.of(firstQuestion, secondQuestion));
        when(questionConverter.convertToString(firstQuestion)).thenReturn("first question text");
        when(questionConverter.convertToString(secondQuestion)).thenReturn("second question text");

        testService.executeTest();

        var inOrder = inOrder(ioService);
        inOrder.verify(ioService).printLine("first question text");
        inOrder.verify(ioService).printLine("second question text");
    }
}
