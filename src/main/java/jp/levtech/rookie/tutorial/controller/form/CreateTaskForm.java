package jp.levtech.rookie.tutorial.controller.form;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * タスクを作成するためのフォーム
 */
@Data
public class CreateTaskForm {

	/**
	 * タスク名を表すプロパティ
	 */
	@NotBlank(message ="タスク名は必須です")
	private String taskName;

}
