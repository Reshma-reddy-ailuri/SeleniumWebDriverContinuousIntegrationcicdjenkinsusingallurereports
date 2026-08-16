package com.jenkinsCICD.DemoTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JenkinsCICDTest {

    WebDriver driver;

    String baseUrl1 = "https://practicetestautomation.com/practice-test-login/";
    String baseUrl2 = "https://www.google.com/";
    String baseUrl3 = "https://login.yahoo.com/";
    String baseUrl4 = "https://www.amazon.com/";
    String baseUrl5 = "https://www.flipkart.com/";
    String baseUrl6 = "https://www.facebook.com/";
    String baseUrl7 = "https://github.com/";
    String baseUrl8 = "https://www.wikipedia.org/";
    String baseUrl9 = "https://www.selenium.dev/";
    String baseUrl10 = "https://www.demoblaze.com/";
    String baseUrl11 = "https://testautomationpractice.blogspot.com/";

    @Test(priority = 0)
    public void NavigateDemo() {

        driver = new ChromeDriver();

        driver.navigate().to(baseUrl1);

        String url = driver.getCurrentUrl();
        System.out.println("URL: " + url);

        driver.quit();
    }

    @Test(priority = 1)
    public void NavigateGoogle() {

        driver = new ChromeDriver();

        driver.get(baseUrl2);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 2)
    public void NavigateYahoo() {

        driver = new ChromeDriver();

        driver.get(baseUrl3);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 3)
    public void NavigateAmazon() {

        driver = new ChromeDriver();

        driver.get(baseUrl4);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 4)
    public void NavigateFlipkart() {

        driver = new ChromeDriver();

        driver.get(baseUrl5);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 5)
    public void NavigateFacebook() {

        driver = new ChromeDriver();

        driver.get(baseUrl6);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 6)
    public void NavigateGithub() {

        driver = new ChromeDriver();

        driver.get(baseUrl7);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 7)
    public void NavigateWikipedia() {

        driver = new ChromeDriver();

        driver.get(baseUrl8);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 8)
    public void NavigateSelenium() {

        driver = new ChromeDriver();

        driver.get(baseUrl9);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 9)
    public void NavigateDemoBlaze() {

        driver = new ChromeDriver();

        driver.get(baseUrl10);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }

    @Test(priority = 10)
    public void NavigatePracticeBlog() {

        driver = new ChromeDriver();

        driver.get(baseUrl11);
        driver.manage().window().maximize();

        String browserTitle = driver.getTitle();
        System.out.println("Title: " + browserTitle);

        String browserUrl = driver.getCurrentUrl();
        System.out.println("URL: " + browserUrl);

        driver.quit();
    }
}