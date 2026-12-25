package jp.co.sss.lms.ct.f03_report;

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
 * 結合テスト レポート機能
 * ケース08
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース08 受講生 レポート修正(週報) 正常系")
public class Case08 {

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

		visibilityTimeout(By.xpath("//li[text()='コース詳細']"), 5);
		assertEquals("コース詳細 | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});
	}

	@Test
	@Order(3)
	@DisplayName("テスト03 提出済の研修日の「詳細」ボタンを押下しセクション詳細画面に遷移")
	void test03() {

		List<WebElement> tags = webDriver.findElements(By.tagName("tr"));
		//二行目指定
		WebElement tag = tags.get(1);

		WebElement detail = tag.findElement(By.cssSelector("input[value='詳細']"));
		detail.click();

		visibilityTimeout(By.xpath("//li[text()='セクション詳細']"), 5);
		assertEquals("セクション詳細 | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「確認する」ボタンを押下しレポート登録画面に遷移")
	void test04() {

		visibilityTimeout(By.cssSelector("input[value='提出済み週報【デモ】を確認する']"), 5);

		scrollTo("200");

		WebElement submissionbutton = webDriver.findElement(
				By.cssSelector("input[value='提出済み週報【デモ】を確認する']"));

		submissionbutton.click();

		visibilityTimeout(By.xpath("//h2[contains(., '週報【デモ】')]"), 5);
		assertEquals("レポート登録 | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 報告内容を修正して「提出する」ボタンを押下しセクション詳細画面に遷移")
	void test05() {

		WebElement textElement = webDriver.findElement(By.id("content_1"));
		textElement.clear();
		textElement.sendKeys("テストコード作成演習:修正文");

		scrollTo("document.body.scrollHeight");

		WebElement submissionElement = webDriver.findElement(By.cssSelector("button.btn-primary[type='submit']"));
		submissionElement.click();

		visibilityTimeout(By.xpath("//li[text()='セクション詳細']"), 5);
		assertEquals("セクション詳細 | LMS", webDriver.getTitle());

		getEvidence(new Object() {
		});
	}

	@Test
	@Order(6)
	@DisplayName("テスト06 上部メニューの「ようこそ○○さん」リンクからユーザー詳細画面に遷移")
	void test06() {

		WebElement nameElement = webDriver.findElement(By.cssSelector("a[href='/lms/user/detail']"));
		nameElement.click();

		pageLoadTimeout(10);
		assertEquals("ユーザー詳細", webDriver.getTitle());

		getEvidence(new Object() {
		});
	}

	@Test
	@Order(7)
	@DisplayName("テスト07 該当レポートの「詳細」ボタンを押下しレポート詳細画面で修正内容が反映される")
	void test07() {

		scrollTo("200");

		WebElement detailbutton = webDriver
				.findElement(By.cssSelector("form[action*='/report/detail'] input[value='詳細']"));
		detailbutton.click();

		visibilityTimeout(By.cssSelector("table.table-hover"), 5);
		assertEquals("レポート詳細 | LMS", webDriver.getTitle());

		List<WebElement> tables = webDriver.findElements(By.cssSelector("table.table-hover"));

		WebElement reportTable = tables.get(tables.size() - 1);
		WebElement text = reportTable.findElement(By.cssSelector("tr:nth-child(2) td"));
		assertEquals("テストコード作成演習:修正文", text.getText());

		getEvidence(new Object() {
		});

	}

}
