package cb.webDriverUtility;

import org.openqa.selenium.Dimension;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void maxiWindow(WebDriver driver)//1
	{
		driver.manage().window().maximize();
	}
	public void reSizebrowser(WebDriver driver, int w, int h)//2
	{
	    Dimension d=new Dimension(w,h);
		driver.manage().window().setSize(d);
	}
	public void dragBrowser(WebDriver driver, int x, int y)//3
	{
	    Point p=new Point(x,y);
		driver.manage().window().setPosition(p);
	}
	public void waitForPageToLoad(WebDriver driver)//4
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void waitForElementPresent(WebDriver driver,WebElement element)//5
	{
		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(30));
		w.until(ExpectedConditions.visibilityOf(element));
	}
	public void waitForElementClick(WebDriver driver,WebElement element)//5
	{
		WebDriverWait w1=new WebDriverWait(driver,Duration.ofSeconds(50));
		w1.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void switchToUrl(WebDriver driver, String partialUrl)//6
	{
		Set<String>set=driver.getWindowHandles();
		for(String w:set)
		{
			WebDriver t=driver.switchTo().window(w);
			String acturl = t.getCurrentUrl();
			if(acturl.contains(partialUrl))
			{
	
			}
		}
	}
		public void switchToTitle(WebDriver driver, String partialTitle)//7
		{
			Set<String>set=driver.getWindowHandles();
			for(String w1:set)
			{
				WebDriver t1=driver.switchTo().window(w1);
				String actitle = t1.getTitle();
				if(actitle.contains(partialTitle))
				{
				
				}
			}
		}
		public void switchToFrame(WebDriver driver, int index)//8
		{
			driver.switchTo().frame(index);
		}
		public void switchToFrame(WebDriver driver, String name)//9
		{
			driver.switchTo().frame(name);
		}
		public void switchToFrame(WebDriver driver, WebElement element)//10
		{
			driver.switchTo().frame(element);
		}
		public void switchToAlertAndAccept(WebDriver driver)//11
		{
			driver.switchTo().alert().accept();
		}
		public void switchToAlertAndcancel(WebDriver driver)//12
		{
			driver.switchTo().alert().dismiss();
		}
		
		public void selectindex(WebElement element, int index)//13
		{
			Select s=new Select(element);
			s.selectByIndex(index);
		}
		public void selectText(WebElement element, String text )//14
		{
			Select s=new Select(element);
			s.selectByVisibleText(text);
		}
		
		public void selectValue(WebElement element, String value)//15
		{
			Select s=new Select(element);
			s.selectByValue(value);
		}
		
		public void mousemoveonElement(WebDriver driver, WebElement element)//16
		{
			Actions a=new Actions(driver);
			a.moveToElement(element).perform();
		}
		
		public void doubleClick(WebDriver driver, WebElement element)//17
		{
			Actions a=new Actions(driver);
			a.doubleClick(element).perform();
		}
		public void dragAndDrop(WebDriver driver, WebElement Src,WebElement dst)//18
		{
			Actions a=new Actions(driver);
			a.dragAndDrop(Src,dst).perform();
		}
		public void rightClick(WebDriver driver, WebElement element)//19
		{
			Actions a=new Actions(driver);
			a.contextClick(element).perform();
		}
		public void clickAndHold(WebDriver driver, WebElement element)//20
		{
			Actions a=new Actions(driver);
			a.clickAndHold(element).perform();
		}
		public void scrollAmt(WebDriver driver, int x, int y)//21
		{
			Actions a=new Actions(driver);
			a.scrollByAmount(x,y).perform();
		}
		public void scrollElemt(WebDriver driver, WebElement element)//22
		{
			Actions a=new Actions(driver);
			a.scrollToElement(element).perform();
		}
		
		public void screnshot(WebDriver driver , String path) throws IOException//23
		{
			TakesScreenshot ts=(TakesScreenshot)driver;
			File temp=ts.getScreenshotAs(OutputType.FILE);
			File perm=new File(path);
			FileHandler.copy(temp, perm);
		}
	public void scrollBrowser(WebDriver driver, int x, int y)//24
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy("+x+","+y+")");
		
	}
	public void scrollBottom(WebDriver driver)//25
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
	public void scrollTop(WebDriver driver)//26
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}
	public void zoom(WebDriver driver, int percentage)//27
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("document.body.style.zoom='"+percentage+"%'");
	}
	public void disableElement(WebDriver driver, String id,String value)//28
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("document.getElementById('"+id+"').value='"+value+"';");

	}
	public void disableArgu(WebDriver driver, WebElement element ,String value)//29
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='"+value+"'",element);

	}
	public void disableElement(WebDriver driver, WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",element);
	}
	
	
	public void scrollToParticularEle(WebDriver driver, WebElement element)//30
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("argument[0].scrollIntowView()",element);
	}
	public void sliders(WebDriver driver,WebElement element , int x, int y)//31
	{
		Actions a=new Actions(driver);  
		a.clickAndHold(element).moveByOffset(x,y).release(element).perform();
	}
}
