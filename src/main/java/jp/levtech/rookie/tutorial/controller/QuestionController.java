package jp.levtech.rookie.tutorial.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jp.levtech.rookie.tutorial.model.Question;
import jp.levtech.rookie.tutorial.repository.QuestionRepository;

/**
 * 質問画面を管理するコントローラー
 */
@Controller
public class QuestionController {
	/**
	 * 質問を管理するリポジトリ
	 */
	private final QuestionRepository questionRepository;

	/**
	 * 質問画面を管理するコントローラーのコンストラクタ
	 *
	 * @param questionRepository 質問を管理するリポジトリ
	 */
	public QuestionController(final QuestionRepository questionRepository) {
		// 質問を管理するリポジトリを初期化する。
		this.questionRepository = questionRepository;
	}

	/**
	 * 質問一覧画面を扱う。
	 *
	 * @param model モデル
	 * @return テンプレート
	 */
	@GetMapping("/question/")
	public String index(Model model) {
		// 質問一覧を表す変数questionsを定義する。
		// 質問を管理するリポジトリに、すべての質問を検索するよう依頼する。
		List<Question> questions = questionRepository.findAll();
		// 変数questionsをテンプレート側からquestionsという名前の変数として利用するための設定を追加する。
		model.addAttribute("questions", questions);
		// レンダリングに利用するテンプレート名を返す。
		return "question/index";
	}
}
