package jp.levtech.rookie.tutorial.repository;

import java.util.List;

import jp.levtech.rookie.tutorial.model.Question;

/**
 * 質問を管理するリポジトリ
 */
public interface QuestionRepository {
	/**
	 * すべての質問を検索する。
	 *
	 * @return 質問一覧
	 */
	List<Question> findAll();
}
