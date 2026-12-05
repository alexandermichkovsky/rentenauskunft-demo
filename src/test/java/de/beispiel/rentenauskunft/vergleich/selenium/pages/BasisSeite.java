package de.beispiel.rentenauskunft.vergleich.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Gemeinsame Basis aller Selenium-Page-Objects.
 * Klassisches Selenium wartet nicht von selbst auf Elemente: Dafür braucht es ein explizites WebDriverWait.
 */
public abstract class BasisSeite {

    protected final WebDriver driver;
    protected final String url;
    private final WebDriverWait warten;

    protected BasisSeite(WebDriver driver, String url) {
        this.driver = driver;
        this.url = url;
        // 4 Sekunden – derselbe Standard wie bei Selenide
        this.warten = new WebDriverWait(driver, Duration.ofSeconds(4));
    }

    public void oeffnen() {
        driver.get(url);
    }

    /** Wartet, bis das Element sichtbar ist, und gibt es zurück. */
    protected WebElement sichtbar(By locator) {
        return warten.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
