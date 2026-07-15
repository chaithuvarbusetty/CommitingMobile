import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;


public class firstTest1 {
    @Test
    public void loginTest() {

        Browser browser=null;
        Page page=null;

        try {
       browser = Playwright.create().chromium().launch(

                new BrowserType.LaunchOptions()

                        .setHeadless(false)
                        .setSlowMo(1000)

        );

       page = browser.newPage();
        page.navigate("https://stage-cattle-monitoring-system.vanixtechnologies.com/login");

        String title = page.title();
        System.out.println(title);

       Assert.assertTrue(title.equals("Cattle Monitoring System"),"Title is  matched");
       //if element not found it try for 30 sec ,its keep on trying.
//        page.locator("input[placeholder='Email']").fill("techaccount@vanix.in");
//        page.locator("input[placeholder='Password']").fill("Password@123");
//        page.locator("button[type='submit']").click();

            page.getByPlaceholder("Email").fill("techaccount@vanix.in");
            page.getByPlaceholder("Password").fill("Password@123");
            page.getByText("Login").click();


          //i added here which i cdid modify
            String dashTitle = page.title();
            System.out.println(dashTitle);





    }
finally {
            page.close();
            browser.close();

    }



    }
}
