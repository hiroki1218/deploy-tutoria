package jp.levtech.rookie.tutorial.model;

import lombok.Value;

@Value
public class Task {

//	タスクIDを表すプロパティ
	private final long taskId;

//	タスク名を表すプロパティ
	private final String taskName;

//	タスクが完了したかを表すプロパティ
	private final boolean completed;
}
