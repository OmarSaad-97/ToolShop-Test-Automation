package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ElementUtilities.*;

public class AccountPage extends BasePage {

    private static final By favoritesMenuItem = By.xpath("//a[@data-test='nav-favorites']");
    private static final By profileMenuItem = By.xpath("//a[@data-test='nav-profile']");
    private static final By invoicesMenuItem = By.xpath("//a[@data-test='nav-invoices']");
    private static final By messagesMenuItem = By.xpath("//a[@data-test='nav-messages']");
    private static final By userDropMenu = By.id("menu");
    private static final By myFavoritesDropMenuItem = By.xpath("//a[@data-test='nav-my-favorites']");
    private static final By myProfileDropMenuItem = By.xpath("//a[@data-test='nav-my-profile']");
    private static final By myInvoicesDropMenuItem = By.xpath("//a[@data-test='nav-my-invoices']");
    private static final By myMessagesDropMenuItem = By.xpath("//a[@data-test='nav-my-messages']");
    private static final By signOutDropMenuItem = By.xpath("//a[@data-test='nav-sign-out']");
    private static final By accountPageTitle = By.xpath("//h1[@data-test='page-title']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");

    public String getAccountPageTitle (){
        scrollToElement(accountPageTitle);
        return getText(accountPageTitle);
    }

    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    public SignInPage clickSignOutDropMenuItem(){
        scrollToElement(signOutDropMenuItem);
        click(signOutDropMenuItem);
        return new SignInPage();
    }

    public void clickUserDropMenu(){
        scrollToElement(userDropMenu);
        click(userDropMenu);
    }

    public FavoritesPage clickFavoritesMenuItem(){
        scrollToElement(favoritesMenuItem);
        click(favoritesMenuItem);
        return new FavoritesPage();
    }

    public FavoritesPage clickMyFavoritesDropMenuItem(){
        scrollToElement(myFavoritesDropMenuItem);
        click(myFavoritesDropMenuItem);
        return new FavoritesPage();
    }

    public ProfilePage clickProfileMenuItem(){
        scrollToElement(profileMenuItem);
        click(profileMenuItem);
        return new ProfilePage();
    }

    public ProfilePage clickMyProfileDropMenuItem(){
        scrollToElement(myProfileDropMenuItem);
        click(myProfileDropMenuItem);
        return new ProfilePage();
    }

    public InvoicesPage clickInvoicesMenuItem(){
        scrollToElement(invoicesMenuItem);
        click(invoicesMenuItem);
        return new InvoicesPage();
    }

    public InvoicesPage clickMyInvoicesDropMenuItem(){
        scrollToElement(myInvoicesDropMenuItem);
        click(myInvoicesDropMenuItem);
        return new InvoicesPage();
    }

    public MessagesPage clickMessagesMenuItem(){
        scrollToElement(messagesMenuItem);
        click(messagesMenuItem);
        return new MessagesPage();
    }

    public MessagesPage clickMyMessagesDropMenuItem(){
        scrollToElement(myMessagesDropMenuItem);
        click(myMessagesDropMenuItem);
        return new MessagesPage();
    }


}
