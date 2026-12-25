package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

/**
 * Provides API service methods for retrieving sales and customer reports.
 *
 * <p>Every report endpoint requires an authenticated user with the administrator role.
 * A request without valid credentials returns {@code 401}. A missing report
 * returns {@code 404}.</p>
 *
 * <p>Report endpoints are relative to the base path configured by {@code report.path}.
 * Some reports accept a {@code year} query parameter. The methods in this class do not
 * expose it yet, so the API applies its default values.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 */
public class Report extends BaseApi {

    /** Base path for all Report API endpoints. */
    private static final String REPORT_PATH = ConfigReader.get("report.path");

    /**
     * Retrieves total sales grouped by billing country.
     *
     * <p>Endpoint: {@code GET /reports/total-sales-per-country}</p>
     *
     * <p>Admin role required. Returns {@code 200} with an array of objects that contain
     * {@code billing_country} and {@code total_sales}.</p>
     *
     * @return API response containing total sales per country
     */
    public Response getTotalSalesPerCountry (){
        return get(REPORT_PATH + "/total-sales-per-country");
    }

    /**
     * Retrieves the ten most purchased products.
     *
     * <p>Endpoint: {@code GET /reports/top10-purchased-products}</p>
     *
     * <p>Admin role required. Returns {@code 200} on success, {@code 401} when the user is
     * not authenticated, and {@code 404} when the report is not found.</p>
     *
     * @return API response containing the top ten purchased products
     */
    public Response getTop10PurchasedProducts (){
        return get(REPORT_PATH + "/top10-purchased-products");
    }

    /**
     * Retrieves the ten best-selling categories.
     *
     * <p>Endpoint: {@code GET /reports/top10-best-selling-categories}</p>
     *
     * <p>Admin role required. Returns {@code 200} with an array of objects that contain
     * {@code name} and {@code count}.</p>
     *
     * @return API response containing the top ten best-selling categories
     */
    public Response getTop10BestSellingCategories (){
        return get(REPORT_PATH + "/top10-best-selling-categories");
    }

    /**
     * Retrieves total sales for a number of recent years.
     *
     * <p>Endpoint: {@code GET /reports/total-sales-of-years?years={years}}</p>
     *
     * <p>Admin role required. The {@code years} query parameter is an integer that defaults
     * to {@code 1} when omitted. This method does not send it, so the default applies.</p>
     *
     * @return API response containing total sales per year
     */
    public Response getTotalSalesOfYears (){
        return get(REPORT_PATH + "/total-sales-of-years");
    }
    /**
     * Retrieves the average sales per month for the default year.
     *
     * <p>Endpoint: {@code GET /reports/average-sales-per-month?year={year}}</p>
     *
     * <p>Admin role required. The {@code year} query parameter is an integer that defaults
     * to {@code 2022} when omitted. This method does not send it, so the default applies.</p>
     *
     * @return API response containing average sales per month
     */
    public Response getAverageSalesPerMonth (){
        return get(REPORT_PATH + "/average-sales-per-month");
    }

    /**
     * Retrieves the average sales per week for the default year.
     *
     * <p>Endpoint: {@code GET /reports/average-sales-per-week?year={year}}</p>
     *
     * <p>Admin role required. The {@code year} query parameter is an integer that defaults
     * to {@code 2022} when omitted. This method does not send it, so the default applies.</p>
     *
     * @return API response containing average sales per week
     */
    public Response getAverageSalesPerWeek (){
        return get(REPORT_PATH + "/average-sales-per-week");
    }

    /**
     * Retrieves the number of customers grouped by country.
     *
     * <p>Endpoint: {@code GET /reports/customers-by-country}</p>
     *
     * <p>Admin role required. Returns {@code 200} with an array of objects that contain
     * {@code amount} and {@code country}.</p>
     *
     * @return API response containing customer counts per country
     */
    public Response getCustomersByCountry (){
        return get(REPORT_PATH + "/customers-by-country");
    }









}
