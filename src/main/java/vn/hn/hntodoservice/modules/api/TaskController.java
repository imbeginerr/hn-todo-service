package vn.hn.hntodoservice.modules.api;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import vn.hn.hntodoservice.modules.business.TaskBusiness;
import vn.hn.hntodoservice.modules.data.ApiResponse;
import vn.hn.hntodoservice.modules.data.TaskData;

@RestController
@RequestMapping(value = "/task")
@Slf4j
public class TaskController {
	
	private final TaskBusiness taskBusiness;
	
	
	public TaskController(TaskBusiness taskBusiness) {
		this.taskBusiness = taskBusiness;
	}
	
	@GetMapping(value = {"/", ""})
	public ApiResponse<Page<TaskData>> findAll(
			@RequestParam(name = "page", defaultValue = "0", required = false) int page,
			@RequestParam(name = "size", defaultValue = "20", required = false) int size,
			@RequestParam(name = "sortDir", defaultValue = "ASC", required = false) String sortDir,
			@RequestParam(name = "sort", required = false) String sort, // Add sort property
			@RequestParam(name = "search", required = false) String search) {
		Page<TaskData> pageTaskData = taskBusiness.findAll(page, size, sortDir, sort, search);
		return ApiResponse.ok(pageTaskData);
	}
	@GetMapping(value = "/{id}")
	public ApiResponse<TaskData> findById(@PathVariable("id") Long id) throws EntityNotFoundException {
		TaskData task = taskBusiness.findById(id);
		return ApiResponse.ok(task);
	}
	
	@PostMapping(value = {""})
	public ApiResponse<TaskData> create( @RequestBody TaskData taskData) {
		taskData = taskBusiness.create(taskData);
		return ApiResponse.ok(taskData);
	}
	
	@PutMapping(value = {"/{id}"})
	public ApiResponse<TaskData> update(@PathVariable("id") Long id,
		 @RequestBody TaskData taskData) throws EntityNotFoundException {
		taskData = taskBusiness.update(id, taskData);
		return ApiResponse.ok(taskData);
	}
	
	@DeleteMapping(value = {"/{id}"})
	public ApiResponse<Void> delete(@PathVariable("id") Long id) throws EntityNotFoundException {
		taskBusiness.delete(id);
		return ApiResponse.ok();
	}
	
}
