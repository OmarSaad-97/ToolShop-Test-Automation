package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import com.toolshop.ui.pages.Cart.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import static com.toolshop.utilities.helpers.ElementUtilities.click;
import static com.toolshop.utilities.helpers.ElementUtilities.scrollToElement;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

/**
 * Page object for the application's home page, the starting point for most tests.
 * <p>
 * Provides navigation to Sign in, Contact, the cart, and the two products used in the tests.
 * Products are located by their image {@code alt} text, so a renamed image breaks the
 * navigation.
 */
public class HomePage extends BasePage {

    private static final By signInBtn = By.xpath("//a[text()='Sign in']");
    private static final By categoriesDropdown = By.xpath("//button[@data-test='nav-categories']");
    private static final By contactBtn = By.xpath("//a[text()='Contact']");
    private static final By cartBtn = By.xpath("//a[@data-test='nav-cart']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By headerLogoLink = By.id("Layer_1");
    private static final By product1 = By.xpath("//img[@alt='Combination Pliers']");
    private static final By product2 = By.xpath("//img[@alt='Pliers']");

    /**
     * Opens the Sign in page from the header.
     *
     * @return the {@link SignInPage} the browser moves to
     */
    public SignInPage goToSignInPage(){
        scrollToElement(signInBtn);
        click(signInBtn);
        return new SignInPage();
    }

    /**
     * Opens the Contact page from the header.
     *
     * @return the {@link ContactPage} the browser moves to
     */
    public ContactPage goToContactPage(){
        scrollToElement(contactBtn);
        click(contactBtn);
        return new ContactPage();
    }

    /**
     * Opens the Combination Pliers product page, waiting up to 5 seconds for its image.
     *
     * @return the {@link ProductPage} for that product
     */
    public ProductPage goToProduct1Page(){
        waitUntilVisible(product1,5);
        scrollToElement(product1);
        click(product1);
        return new ProductPage();
    }

    /**
     * Opens the Pliers product page, waiting up to 5 seconds for its image.
     *
     * @return the {@link ProductPage} for that product
     */
    public ProductPage goToProduct2Page(){
        waitUntilVisible(product2,5);
        scrollToElement(product2);
        click(product2);
        return new ProductPage();
    }

    /**
     * Opens the cart from the header.
     *
     * @return the {@link CartPage} the browser moves to
     */
    public CartPage goToCartPage(){
        scrollToElement(cartBtn);
        click(cartBtn);
        return new CartPage();
    }

    /** Opens the categories menu in the header. */
    public void clickCategoriesDropdown(){
        scrollToElement(categoriesDropdown);
        click(categoriesDropdown);
    }

    /**
     * Checks whether the first product image is visible, waiting up to 10 seconds.
     *
     * @return {@code true} if the page has loaded, {@code false} if the wait times out
     */
    public boolean isLoaded() {
        try {
            waitUntilVisible(product1,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

}