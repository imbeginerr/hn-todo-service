package vn.hn.hntodoservice.modules.dao.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.hn.hntodoservice.modules.dao.model.Task;

import java.util.Optional;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

	private final TaskRepo repo;

	public TaskServiceImpl(TaskRepo repo) {
		this.repo = repo;
	}

	@Override
	public void deleteById(Long id) {
		repo.deleteById(id);
	}


	@Override
	public Optional<Task> findById(Long id) {
		return repo.findById(id);
	}
	
	@Override
	public Page<Task> findAll(String search, Pageable pageable){
		return repo.findAll(TaskSpecifications.quickSearch(search), pageable);
	}
	

	@Override
	public Task save(Task task) {
		return repo.save(task);
	}

}
