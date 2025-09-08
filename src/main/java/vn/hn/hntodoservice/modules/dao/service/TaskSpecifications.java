package vn.hn.hntodoservice.modules.dao.service;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import vn.hn.hntodoservice.modules.dao.model.Task;

import java.util.ArrayList;
import java.util.List;

class TaskSpecifications {

	private TaskSpecifications() {

	}

	public static Specification<Task> quickSearch(final String search) {
		return (root, query, cb) -> {
			List<Predicate> predicates = new ArrayList<>();
			
			return cb.and(predicates.toArray(new Predicate[]{}));
		};
	}

}
