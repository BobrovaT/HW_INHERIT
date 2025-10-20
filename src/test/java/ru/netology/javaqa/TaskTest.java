package ru.netology.javaqa;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    @Test
    public void titleTrueTest() {
        SimpleTask task = new SimpleTask(123, "Включить свет");
        Assertions.assertTrue(task.matches("Включить свет"));
    }

    @Test
    public void titleFalseTest() {
        SimpleTask task = new SimpleTask(123, "Выключить свет");
        Assertions.assertFalse(task.matches("321"));
    }

    @Test
    public void subtasksTrueTest() {
        Epic task = new Epic(123, new String[] {"созвон, собрание, тимбилдинг"});
        Assertions.assertTrue(task.matches("тимбилдинг"));
    }

    @Test
    public void subtasksFalseTest() {
        Epic task = new Epic(123, new String[] {"созвон, собрание, тимбилдинг"});
        Assertions.assertFalse(task.matches("вебинар"));
    }

    @Test
    public void topicTrueTest() {
        Meeting task = new Meeting(123, "созвон", "Итоги года", "18.12.2025");
        Assertions.assertTrue(task.matches("созвон"));
    }

    @Test
    public void projectTrueTest() {
        Meeting task = new Meeting(123, "созвон", "Итоги года", "18.12.2025");
        Assertions.assertTrue(task.matches("Итоги года"));
    }

    @Test
    public void startFalseTest() {
        Meeting task = new Meeting(123, "созвон", "Итоги года", "18.12.2025");
        Assertions.assertFalse(task.matches("18.12.2025"));
    }

}