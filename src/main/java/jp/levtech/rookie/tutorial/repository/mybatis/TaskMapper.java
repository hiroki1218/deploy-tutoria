package jp.levtech.rookie.tutorial.repository.mybatis;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;

import jp.levtech.rookie.tutorial.model.Task;

/**
 * タスクのマッパー
 */
@Mapper
public interface TaskMapper {

	List<Task> findAll();

	Optional<Task> findById(long taskId);

	void register(Task task);

	void update(Task task);

	void delete(Task task);
}
