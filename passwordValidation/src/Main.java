//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import com.microsft.playwright.*;
import com.microsoft.playwright.assertion.PlaywrightAssertions;
import org.juint.jupiter.api.*;
import org.junit.*;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        static Playwright playwright;
        static Browser browser;
        BrowserContext context;
        Page page;

        @BeforeTest
        public void setup()
        {
            Playwright Playwright.create();
            browser = playwfright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            context=browser.newContext();
            page =context.newPage();
            page.navigate("https://practicetestautomation.com/practice-test-login/");
        }


        @AfterTest
        public void closeBrowser()
        {
            context.close();
            browser.close();
            playwright.close();
        }
        @Test
        public void passwordcheckNull(String pass)
        {
            page.locator("#username").fill("student");
            page.locator("#password").fill("");
            page.locator("#submit").click();
            page.locatory("#error").inner_text()
            expect(page.locator("#error")).to_have_text("Your password is invalid!");
        }
        @Test
        public void passwordcheckAtleastOneUppercase(String pass)
        {
            page.locator("#username").fill("student");
            page.locator("#password").fill("password");
            page.locator("#submit").click();
            page.locatory("#error").inner_text()
            expect(page.locator("#error")).to_have_text("Your password is invalid!");
        }
        @Test
        public void passwordcheckAtleastOneLowercase(String pass)
        {
            page.locator("#username").fill("student");
            page.locator("#password").fill("PASSWORD");
            page.locator("#submit").click();
            page.locatory("#error").inner_text()
            expect(page.locator("#error")).to_have_text("Your password is invalid!");
        }
        @Test
        public void passwordcheckAtleastAlphaNumeric(String pass)
        {
            page.locator("#username").fill("student");
            page.locator("#password").fill("Password");
            page.locator("#submit").click();
            page.locatory("#error").inner_text()
            expect(page.locator("#error")).to_have_text("Your password is invalid!");
        }
        @Test
        public void passwordcheckAtleastEightCharacter(String pass)
        {
            page.locator("#username").fill("student");
            page.locator("#password").fill("Pass");
            page.locator("#submit").click();
            page.locatory("#error").inner_text()
            expect(page.locator("#error")).to_have_text("Your password is invalid!");
        }
        }
}