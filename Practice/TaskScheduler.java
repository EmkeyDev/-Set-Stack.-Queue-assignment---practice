package Practice;

import java.util.ArrayDeque;

public class TaskScheduler {
    // Основная очередь для хранения задач
    private ArrayDeque<String> taskQueue = new ArrayDeque<>();

    // Метод для добавления задачи
    public void addTask(String task, boolean highPriority) {
        if (highPriority) {
            // Если приоритет высокий, добавляем в начало (в голову)
            taskQueue.addFirst(task);
            System.out.println("High priority task added: " + task);
        } else {
            // Если приоритет обычный, добавляем в конец (в хвост)
            taskQueue.addLast(task);
            System.out.println("Normal task added: " + task);
        }
    }

    // Метод для выполнения (удаления) задачи из начала очереди
    public void processTask() {
        if (!taskQueue.isEmpty()) {
            // Извлекаем самую первую задачу
            String current = taskQueue.pollFirst();
            System.out.println("Processing: " + current);
        } else {
            System.out.println("No tasks to process.");
        }
    }

    public static void main(String[] args) {
        TaskScheduler scheduler = new TaskScheduler();

        // Добавляем обычные задачи
        scheduler.addTask("Clean the room", false);
        scheduler.addTask("Write some code", false);

        // Добавляем срочную задачу (она встанет ПЕРЕД всеми)
        scheduler.addTask("ANSWER THE PHONE!", true);

        // Выполняем задачи по порядку
        scheduler.processTask(); // Сначала выполнится срочная
        scheduler.processTask(); // Затем первая обычная
    }
}
