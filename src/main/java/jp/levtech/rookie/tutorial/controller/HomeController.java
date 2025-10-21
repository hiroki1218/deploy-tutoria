package jp.levtech.rookie.tutorial.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * ホーム画面を管理するコントローラー
 */
@Controller
public class HomeController {

	/**
	 * ホーム画面を扱う。
	 *
	 * @return テンプレート
	 */
	@GetMapping("/")
	public String index() {
		// レンダリングに利用するテンプレート名を返す。
		return "home/index";
	}

	/**
	 * ログイン画面を扱う。
	 *
	 * @return テンプレート
	 */
	@GetMapping("/login")
	public String login() {
		// レンダリングに利用するテンプレート名を返す。
		return "home/login";
	}

}
