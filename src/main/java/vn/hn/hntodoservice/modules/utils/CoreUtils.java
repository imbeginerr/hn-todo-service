package vn.hn.hntodoservice.modules.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

public final class CoreUtils {
	public static PageRequest getPageRequest(int page, int size, String sortDir, String sort) {
		Sort.Direction direction = sortDir.equalsIgnoreCase("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;
		Sort sortObj = (sort != null && !sort.isEmpty()) ? Sort.by(direction, sort) : Sort.unsorted();
		return PageRequest.of(page, size, sortObj);
	}
}
