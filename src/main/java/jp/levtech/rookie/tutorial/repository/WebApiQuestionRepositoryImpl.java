package jp.levtech.rookie.tutorial.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import jp.levtech.rookie.tutorial.model.Question;
import lombok.Value;

/**
 * Web APIで質問を管理するリポジトリ
 */
@Repository
public class WebApiQuestionRepositoryImpl implements QuestionRepository {
	/**
	 * REST APIのクライアント
	 */
	private final RestClient restClient;

	/**
	 * Web APIで質問を管理するリポジトリのコンストラクタ
	 */
	public WebApiQuestionRepositoryImpl(final RestClient restClient) {
		// REST APIのクライアントを初期化する。
		this.restClient = restClient;
	}

	/**
	 * すべての質問をWeb APIから検索する。
	 */
	@Override
	public List<Question> findAll() {
		QuestionsResponse response = restClient
				// GETメソッドを指定する。
				.get()
				// 基本となるURLに対してパス questions を追加する。
				.uri("questions")
				// REST APIへリクエストする。
				.retrieve()
				// REST APIのレスポンスを QuestionsResponse にマッピングする。
				.body(QuestionsResponse.class);

		// REST APIのレスポンスからモデルに変換する。
		List<Question> questions = new ArrayList<>();
		for (QuestionsResponse.QuestionData getQuestion : response.getQuestions()) {
			Question question = new Question(getQuestion.getId(), getQuestion.getTitle());
			questions.add(question);
		}
		return questions;
	}

	/**
	 * GET /questions のレスポンス
	 */
	@Value
	private static class QuestionsResponse {
		/**
		 * 質問一覧 {@code .questions}
		 */
		private final List<QuestionData> questions;

		/**
		 * 質問 {@code .questions[]}
		 */
		@Value
		private static class QuestionData {
			/**
			 * 質問ID {@code .questions[].id}
			 */
			private final String id;

			/**
			 * 質問のタイトル {@code .questions[].title}
			 */
			private final String title;
		}
	}
}
