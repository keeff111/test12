package test.example.domain.dto;

import test.example.domain.entity.Priority;
import test.example.domain.entity.Task;

public record TaskResponse(
        Long id,
        String title,
        boolean done,
        Priority priority
) {

    /**
     * TODO ✅
     * 1. Task 엔티티를 TaskResponse DTO로 변환하는 정적 팩토리 메서드를 구현하세요.
     * 2. Entity를 직접 외부로 노출하지 않도록 모든 필드를 매핑해야 합니다.
     * 3. null 반환은 허용되지 않습니다.
     */
    public static TaskResponse from(Task task) {

        return new TaskResponse(task.getId(), task.getTitle(), task.isDone(), task.getPriority());
    }
}

