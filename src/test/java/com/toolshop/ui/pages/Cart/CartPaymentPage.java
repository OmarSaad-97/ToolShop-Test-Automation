package com.toolshop.ui.pages.Cart;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilClickable;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

/**
 * Page object for the payment step of the checkout flow, after the billing address.
 * <p>
 * Provides the payment method and installment dropdowns, the gift card fields, and the
 * Finish button that places the order.
 * <p>
 * <b>Order matters:</b> the gift card fields are hidden until "Gift Card" is selected in the
 * payment method dropdown. Set {@code payment_method} before the gift card fields. Otherwise
 * the wait for those fields times out.
 * <p>
 * This class extends {@link CartPage} so it can reuse the cart helpers.
 */
public class CartPaymentPage extends CartPage{

    private static final By sectionTitle = By.xpath("//div//h3[text()='Payment']");
    private static final By paymentMethodDropdown = By.id("payment-method");
    private static final By paymentSuccessfulMessage = By.xpath("//div[@data-test='payment-success-message']");
    private static final By paymentConfirmationMessage = By.id("order-confirmation");
    private static final By checkoutBtn = By.xpath("//button[@data-test='finish']");

    private static final By monthlyInstallmentsDropdown = By.id("monthly_installments");

    private static final By giftCardNumber = By.id("gift_card_number");
    private static final By giftCardValidationCode = By.id("validation_code");

    private static final By anyError = By.cssSelector("[class$='-star-inserted']");

    /**
     * Checks whether the Payment heading is visible.
     *
     * @return {@code true} if the section is shown, {@code false} otherwise
     */
    public boolean isSectionLoaded() {
        return isLoaded(sectionTitle);
    }

    /**
     * Checks whether the payment success message is visible.
     *
     * @return {@code true} if the message is shown, {@code false} otherwise
     */
    public boolean isPaymentSuccessful() {
        return isLoaded(paymentSuccessfulMessage);
    }

    /**
     * Checks whether the order confirmation element is visible.
     *
     * @return {@code true} if the order is confirmed, {@code false} otherwise
     */
    public boolean isOrderConfirmed() {
        return isLoaded(paymentConfirmationMessage);
    }

    /**
     * Checks whether the Finish button is enabled.
     *
     * @return {@code true} if the button is enabled, {@code false} otherwise
     */
    public boolean isCheckoutBtnEnabled() {
        return isEnabled(checkoutBtn);
    }

    /**
     * Selects a payment method by its visible label.
     * <p>
     * Selecting "Gift Card" reveals the gift card fields. A blank value is ignored, so the
     * disabled placeholder stays selected.
     *
     * @param paymentMethod the visible label, such as {@code "Gift Card"}; blank to skip
     */
    public void setPaymentMethod(String paymentMethod) {
        waitUntilVisible(paymentMethodDropdown,2);
        scrollToElement(paymentMethodDropdown);
        if (paymentMethod.isBlank()) {
            return ;  // placeholder option with value=""
        } else {
            selectDropdownByVisibleText(paymentMethodDropdown,paymentMethod);
        }

    }

    /**
     * Selects a monthly installment option by its visible label. A blank value is ignored.
     *
     * @param monthlyInstallments the visible label of the option; blank to skip
     */
    public void setMonthlyInstallments(String monthlyInstallments) {
        waitUntilVisible(monthlyInstallmentsDropdown,2);
        scrollToElement(monthlyInstallmentsDropdown);
        if (monthlyInstallments.isBlank()) {
            return ;  // placeholder option with value=""
        } else {
            selectDropdownByVisibleText(monthlyInstallmentsDropdown,monthlyInstallments);
        }

    }

    /**
     * Types the gift card number. Waits up to 5 seconds for the field, which appears only
     * after "Gift Card" is selected.
     *
     * @param cardNumber the gift card number to enter
     */
    public void setGiftCardNumber(String cardNumber) {
        waitUntilVisible(giftCardNumber,5);
        scrollToElement(giftCardNumber);
        setText(giftCardNumber, cardNumber);
    }

    /**
     * Types the gift card validation code. Waits up to 5 seconds for the field, which appears
     * only after "Gift Card" is selected.
     *
     * @param validationCode the validation code to enter
     */
    public void setGiftCardValidationCode(String validationCode) {
        waitUntilVisible(giftCardValidationCode,5);
        scrollToElement(giftCardValidationCode);
        setText(giftCardValidationCode, validationCode);
    }

    /**
     * Waits up to 2 seconds for the Finish button to become enabled, then clicks it to place
     * the order.
     */
    public void clickCheckoutButton() {
        waitUntilClickable(checkoutBtn,2);
        scrollToElement(checkoutBtn);
        click(checkoutBtn);
    }


    /**
     * Collects the text of every visible validation message on the page.
     * <p>
     * Covers elements whose class ends in {@code -star-inserted}. Hidden elements and empty
     * text are excluded.
     *
     * @return the visible, non-empty error messages; an empty list if none are shown
     */
    public List<String> getVisibleErrors() {
        return driver.findElements(anyError).stream()
                .filter(WebElement::isDisplayed)
                .map(e -> e.getText().trim())
                .filter(text -> !text.isEmpty())
                .toList();
    }

    /**
     * Waits up to 2 seconds for a validation error or the order confirmation.
     * <p>
     * Returns without failing on timeout. Callers should check the outcome with their own
     * assertions.
     */
    public void waitForOutcome() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(d -> !getVisibleErrors().isEmpty() || isOrderConfirmed());
        } catch (TimeoutException ignored) {
            // Let the test's assertion report the state.
        }
    }









}