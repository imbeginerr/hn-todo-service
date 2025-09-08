package vn.hn.hntodoservice.modules.business;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import vn.hn.hntodoservice.modules.dao.model.Task;
import vn.hn.hntodoservice.modules.dao.service.TaskService;
import vn.hn.hntodoservice.modules.data.TaskData;
import vn.hn.hntodoservice.modules.utils.CoreUtils;

import java.util.Optional;

@Service
public class TaskBusiness {
	
	private final TaskService taskService;
	
	public TaskBusiness(TaskService taskService) {
		this.taskService = taskService;
	}
	
	public Page<TaskData> findAll(int page, int size, String sortDir, String sort, String search) {
		final Page<Task> pageTask = taskService.findAll(search, CoreUtils.getPageRequest(page, size, sortDir, sort));
		return pageTask.map(this::convertToTaskData);
	}
	
	private TaskData convertToTaskData(Task task) {
		TaskData taskData = new TaskData();
		taskData.setId(task.getId());
		taskData.setTitle(task.getTitle());
		taskData.setCompleted(Boolean.TRUE.equals(task.getCompleted()));
		
		return taskData;
	}
	
	public TaskData findById(Long id) throws RuntimeException {
		Optional<Task> optional = taskService.findById(id);
		if (optional.isEmpty()) {
			throw new EntityNotFoundException("Task not found", new EntityNotFoundException());
		}
		Task task = optional.get();
		return convertToTaskData(task);
	}
	
	public TaskData create(TaskData taskData) {
		Task task = new Task();
		return save(task, taskData);
	}
	
	private TaskData save(Task task, TaskData taskData) {
		task.setTitle(taskData.getTitle());
		task.setCompleted(Boolean.TRUE.equals(taskData.getCompleted()));
		return convertToTaskData(taskService.save(task));
	}
	
	public TaskData update(Long id, TaskData taskData) throws EntityNotFoundException {
		Optional<Task> optionalTask = taskService.findById(id);
		if (optionalTask.isEmpty()) {
			throw new EntityNotFoundException("Task not found", new EntityNotFoundException());
		}
		Task task = optionalTask.get();
		return save(task, taskData);
	}
	
	public void delete(Long id) throws EntityNotFoundException {
		Optional<Task> optional = taskService.findById(id);
		if (optional.isEmpty()) {
			throw new EntityNotFoundException("Task not found", new EntityNotFoundException());
		}
		Task task = optional.get();
		taskService.deleteById(task.getId());
	}
	
}
