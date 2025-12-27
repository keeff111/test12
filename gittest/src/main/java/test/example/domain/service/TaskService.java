package test.example.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import test.example.domain.dto.TaskRequest;
import test.example.domain.dto.TaskResponse;
import test.example.domain.entity.Priority;
import test.example.domain.entity.Task;
import test.example.domain.exception.TaskNotFoundException;
import test.example.domain.repository.TaskRepository;

import java.util.*;

import static test.example.domain.entity.Priority.*;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findAll(Boolean done) {
        // TODO 1
        // done이 null이면 모든 Task 조회, 아니면 done 상태만 조회
        // 우선순위 높은 순으로 정렬
        List<Task> tasks = taskRepository.findAll();
        List<TaskResponse> taskResponses = new ArrayList<>();
        if (done == null) {
            for (Task task : tasks) {
                taskResponses.add(TaskResponse.from(task));
            }
            return taskResponses;
        } else {
            for (Task task : tasks) {
                if (done) {
                    taskResponses.add(TaskResponse.from(task));
                }
            }
        }
        return taskResponses;
    }

    private Comparator<Task> priorityComparator() {
        return Comparator.comparing(
                task -> task.getPriority(),
                Comparator.reverseOrder()
        );
    }

    @Transactional
    public void markDone(Long id) {
        // TODO 2
        // Task 존재 여부 확인 후 완료 처리
        // 존재하지 않으면 예외 발생

        Task task = taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException(id));
        task.markDone();
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findByCondition(Boolean done, Priority priority) {
        // TODO 3
        // done, priority가 null일 수 있습니다.
        // null이면 해당 조건은 무시


        if (done == null && priority == null) {

        }
        return null;
    }

    @Transactional
    public TaskResponse createTask(String title, Priority priority) {
        // TODO 4
        // priority가 null이면 LOW로 설정
        if (priority == null) {
            priority = LOW;
        }
        Task task = new Task(title, priority);
        taskRepository.save(task);
        return TaskResponse.from(task);
    }

    @Transactional
    public void deleteTask(Long id) {
        // TODO 5
        // 존재하지 않으면 예외 발생
        taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException(id));
        taskRepository.deleteById(id);
    }

    @Transactional
    public TaskResponse updateTitle(Long id, String newTitle) {
        // TODO 6
        // 존재하지 않으면 예외 발생
        Task task = taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException(id));
        task.changeTitle(newTitle);
        return TaskResponse.from(task);
    }

    @Transactional(readOnly = true)
    public Map<Priority, Long> countByPriority() {
        // TODO 7

        Map<Priority, Long> map = new HashMap<>();
        List<Task> tasks = taskRepository.findAll();
        for (Task task : tasks) {
            map.put(task.getPriority(),map.getOrDefault(task.getPriority(),0L) + 1);
        }
        return map;
    }

    @Transactional(readOnly = true)
    public double calculateCompletionRate() {
        // TODO 8
        List<Task> tasks = taskRepository.findAll();
        int count = 0;
        for (Task task : tasks) {
            if (task.isDone()) {
                count++;
            }
        }
        return count/tasks.size();
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findRecentTasks() {
        // TODO 9

        List<TaskResponse> taskResponses = new ArrayList<>();
        List<Task> tasks = taskRepository.findTop5ByOrderByCreatedAtDesc();
        for (Task task : tasks) {
            taskResponses.add(TaskResponse.from(task));
        }
        return taskResponses;
    }

    @Transactional(readOnly = true)
    public Page<TaskResponse> searchTasks(String keyword, Pageable pageable) {
        // TODO 10

        return null;
    }


}
