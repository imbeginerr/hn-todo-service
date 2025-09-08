package vn.hn.hntodoservice.modules.data;

import lombok.Data;

@Data
public class TaskData {
	private Long id;
	private String title;
	private Boolean completed;
}
