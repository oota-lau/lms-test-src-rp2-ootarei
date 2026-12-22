package jp.co.sss.lms.ct.f02_faq;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * 結合テスト よくある質問機能
 * ケース05
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース05 キーワード検索 正常系")
public class Case05 {

	/** 前処理 */
	@BeforeAll
	static void before() {
		createDriver();
	}

	/** 後処理 */
	@AfterAll
	static void after() {
		closeDriver();
	}

	@Test
	@Order(1)
	@DisplayName("テスト01 トップページURLでアクセス")
	void test01() {
		goTo("http://localhost:8080/lms/");
		assertEquals("ログイン | LMS", webDriver.getTitle(), "ログイン画面に遷移できていません");
		getEvidence(new Object() {
		});
	}

	@Test
	@Order(2)
	@DisplayName("テスト02 初回ログイン済みの受講生ユーザーでログイン")
	void test02() {

		WebElement idElement = webDriver.findElement(By.id("loginId"));
		idElement.sendKeys("StudentAA02");

		WebElement passElement = webDriver.findElement(By.id("password"));
		passElement.sendKeys("StudentAA02");

		WebElement button = webDriver.findElement(By.cssSelector("input[type='submit']"));
		button.click();

		pageLoadTimeout(3);
		assertEquals("コース詳細 | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});
	}

	@Test
	@Order(3)
	@DisplayName("テスト03 上部メニューの「ヘルプ」リンクからヘルプ画面に遷移")
	void test03() {
		WebElement dropDown = webDriver.findElement(By.linkText("機能"));
		dropDown.click();
		WebElement help = webDriver.findElement(By.linkText("ヘルプ"));
		help.click();

		assertEquals("ヘルプ | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「よくある質問」リンクからよくある質問画面を別タブに開く")
	void test04() {
		String handle = webDriver.getWindowHandle();

		WebElement faq = webDriver.findElement(By.linkText("よくある質問"));
		faq.click();

		for (String newHandle : webDriver.getWindowHandles()) {
			if (!newHandle.equals(handle)) {
				webDriver.switchTo().window(newHandle);
				break;
			}
		}

		assertEquals("よくある質問 | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});

	}

	@Test
	@Order(5)
	@DisplayName("テスト05 キーワード検索で該当キーワードを含む検索結果だけ表示")
	void test05() {
		WebElement form = webDriver.findElement(By.id("form"));
		form.sendKeys("研修");
		WebElement formButton = webDriver.findElement(By.cssSelector("input[type='submit']"));
		formButton.click();

		List<WebElement> questionElements = webDriver.findElements(By.cssSelector("dl dt span:nth-child(2)"));

		WebElement question1 = questionElements.get(0);
		assertEquals("助成金書類の作成方法が分かりません", question1.getText());

		WebElement question2 = questionElements.get(1);
		assertEquals("研修の申し込みはどのようにすれば良いですか？", question2.getText());

		getEvidence(new Object() {
		}, "1");

		scrollTo("document.body.scrollHeight");

		getEvidence(new Object() {
		}, "2");

		scrollTo("0");
	}

	@Test
	@Order(6)
	@DisplayName("テスト06 「クリア」ボタン押下で入力したキーワードを消去")
	void test06() {

		WebElement formButton = webDriver.findElement(By.cssSelector("input[type='button']"));
		formButton.click();

		WebElement keyword = webDriver.findElement(By.id("form"));
		assertEquals("", keyword.getText());

		getEvidence(new Object() {
		});
	}

}
