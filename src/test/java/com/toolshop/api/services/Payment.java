package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.payment.PaymentRequest;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

/**
 * Provides API service methods for checking payments.
 *
 * <p>This class encapsulates the Payment endpoint exposed by the toolshop API.
 * The check validates a payment method and its details, and it does not
 * create an order or charge a customer.</p>
 *
 * <p>The request body is a {@link PaymentRequest} with two parts:</p>
 * <ul>
 *   <li>{@code payment_method}: one of {@code bank-transfer}, {@code cash-on-delivery},
 *       {@code credit-card}, {@code buy-now-pay-later}, or {@code gift-card}</li>
 *   <li>{@code payment_details}: the object that matches the chosen method</li>
 * </ul>
 *
 * <p>On success the API returns {@code 200} with a {@code message} field, for
 * example {@code "Success status"}.</p>
 *
 * <p>Payment details include sensitive data such as card numbers and CVVs.
 * Avoid logging the full request body or attaching it to reports without masking
 * those fields.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /payment}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see PaymentRequest
 */
public class Payment extends BaseApi {

    /** Base path for all Payment API endpoints. */
    private static final String PAYMENT_PATH = ConfigReader.get("payment.path");

    public Response checkPayment (PaymentRequest paymentRequest){
        return post(PAYMENT_PATH + "/check", paymentRequest);
    }


}
