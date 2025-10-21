package jp.levtech.rookie.tutorial.repository;

import java.util.List;
import java.util.Optional;

import jp.levtech.rookie.tutorial.model.Task;
public interface TaskRepository {

//	全てのタスクを検索する。
	List<Task> findAll();

//	タスクIDからタスクを検索する
	Optional<Task> findById(long taskId);

//	タスクを登録する
	void register(Task task);

//	タスクを更新する
	void update(Task task);

//	タスクを削除する
	void delete(Task task);

}
