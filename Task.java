package entity;

public class Task extends WorkItem {
    public Task(String id, String title, String description, Integer estimatePoints) {
        super(id, WorkItemType.TASK, title, description, estimatePoints);
    }
}
