package jp.levtech.rookie.tutorial.model;

import lombok.Value;

/**
 * 質問を表すモデル
 */
@Value
public class Question {
	/**
	 * 質問IDを表すプロパティ
	 */
	private final String questionId;

	/**
	 * 質問タイトルを表すプロパティ
	 */
	private final String questionTitle;
}
