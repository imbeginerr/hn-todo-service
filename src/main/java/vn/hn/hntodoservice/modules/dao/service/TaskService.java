package vn.hn.hntodoservice.modules.dao.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.hn.hntodoservice.modules.dao.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskService {

	void deleteById(Long id);

	Page<Task> findAll(String search, Pageable pageable);

	Optional<Task> findById(Long id);

	Task save(Task task);

}
