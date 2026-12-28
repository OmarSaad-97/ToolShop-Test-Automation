package com.toolshop.api.tests;

import com.toolshop.api.base.BaseApiTest;
import com.toolshop.api.models.request.QueryRequest;
import com.toolshop.api.models.response.BrandResponse;
import com.toolshop.api.models.response.category.CategoryResponse;
import com.toolshop.api.models.response.product.PaginatedProductResponse;
import com.toolshop.api.services.Brand;
import com.toolshop.api.services.Category;
import com.toolshop.api.services.Product;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.testdata.ApiExcelTestCases;
import com.toolshop.utilities.testdata.ApiTestCaseRow;
import com.toolshop.utilities.testdata.ApiTestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Map;
import java.util.stream.Stream;


public class ProductServicesTests extends BaseApiTest {


    static Stream<ApiTestCaseRow> filterProductCases() {return ApiExcelTestCases.forParameterGroup("PROD_FILTER").stream();}
    /** Passes the value to the matching argument. The other arguments stay null, so they are not sent. */
    private Response applyFilter(Product product, String key, String value) {
        return switch (key) {
            case "by_brand"    -> product.searchProducts(value, null, null, null, null, null);
            case "by_category" -> product.searchProducts(null, value, null, null, null, null);
            case "is_rental"   -> product.searchProducts(null, null, value, null, null, null);
            case "between"     -> product.searchProducts(null, null, null, value, null, null);
            case "sort"        -> product.searchProducts(null, null, null, null, value, null);
            case "page"        -> product.searchProducts(null, null, null, null, null, Integer.valueOf(value));
            default -> throw new IllegalArgumentException("Unknown filter: " + key);
        };
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("filterProductCases")
    @DisplayName("Search Products using Filters")
    @Tag("Positive")
    public void filterProductsTest(ApiTestCaseRow tc)
    {
        try{

            String cell = ApiExcelTestCases.resolve(tc.requestParameter()).trim();
            if (cell.isEmpty() || cell.equalsIgnoreCase("none")) {
                Response response = new Product().searchProducts(null, null, null, null, null, null);
                ApiTestResultRecorder.verifyStatus(tc, response);
                return;
            }

            String[] parts = cell.split("=", 2);
            String key = parts[0].trim();
            String value = parts[1].trim();

            if (value.equals("<brandId>")) {
                Brand brand = new Brand();
                value = brand.getBrands().jsonPath().getList(".", BrandResponse.class).getFirst().getId();
            } else if (value.equals("<categoryId>")) {
                Category category = new Category();
                value = category.getCategories().jsonPath().getList(".", CategoryResponse.class).getFirst().getId();
            }

            Product product = new Product();
            Response response = applyFilter(product, key, value);

            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<ApiTestCaseRow> searchProductByQueryPositiveCases() {return ApiExcelTestCases.forParameterGroup("PROD_SEARCH_QUERY_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByQueryPositiveCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Positive")
    public void searchProductByQueryPositiveTests(ApiTestCaseRow tc)
    {
        try{

            String[] parts = ApiExcelTestCases.resolve(tc.requestBody()).split("=", 2);
            String key = parts[0].trim();
            String value = parts[1].trim();


            Product product = new Product();
            Response response = product.searchProductsQuery(new QueryRequest(value,1));

            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> searchProductByQueryNegativeCases() {return ApiExcelTestCases.forParameterGroup("PROD_SEARCH_QUERY_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByQueryNegativeCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Negative")
    public void searchProductByQueryNegativeTests(ApiTestCaseRow tc)
    {
        try{

            String value;
            Product product = new Product();
            if (!ApiExcelTestCases.resolve(tc.requestBody()).equals("None")) {
                String[] parts = ApiExcelTestCases.resolve(tc.requestBody()).split("=", 2);
                value = parts[1].trim();
                Response response = product.searchProductsQuery(new QueryRequest(value,1));
                ApiTestResultRecorder.verifyStatus(tc, response);
            }
            else {
                Response response = product.searchProductsQuery(Map.of("page",1));
                ApiTestResultRecorder.verifyStatus(tc, response);
            }

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }



    static Stream<ApiTestCaseRow> searchProductByGETPositiveCases() {return ApiExcelTestCases.forParameterGroup("PROD_SEARCH_GET_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByGETPositiveCases")
    @DisplayName("Search Products by Valid Name using GET")
    @Tag("Positive")
    public void searchProductByGETPositiveTests(ApiTestCaseRow tc)
    {
        try{

            String[] parts = ApiExcelTestCases.resolve(tc.requestBody()).split("=", 2);
            String key = parts[0].trim();
            String value = parts[1].trim();


            Product product = new Product();
            Response response = product.searchProductsQuery(value,1);

            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> searchProductByGETNegativeCases() {return ApiExcelTestCases.forParameterGroup("PROD_SEARCH_GET_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByGETNegativeCases")
    @DisplayName("Search Products by Valid Name using GET")
    @Tag("Negative")
    public void searchProductByGETNegativeTests(ApiTestCaseRow tc)
    {
        try{

            String value;
            Product product = new Product();
            if (!ApiExcelTestCases.resolve(tc.requestBody()).equals("None")) {
                String[] parts = ApiExcelTestCases.resolve(tc.requestBody()).split("=", 2);
                value = parts[1].trim();
                Response response = product.searchProductsQuery(new QueryRequest(value,1));
                ApiTestResultRecorder.verifyStatus(tc, response);
            }
            else {
                Response response = product.searchProductsQuery("",1);
                ApiTestResultRecorder.verifyStatus(tc, response);
            }

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }



    static Stream<ApiTestCaseRow> getProductDetailsPositiveCases() {return ApiExcelTestCases.forParameterGroup("PROD_DETAIL_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getProductDetailsPositiveCases")
    @DisplayName("View Product Details with valid ID")
    @Tag("Positive")
    public void getProductDetailsPositiveTests(ApiTestCaseRow tc)
    {
        try{

            Product product = new Product();
            String productId = product.getProducts().jsonPath().getObject(".", PaginatedProductResponse.class).getData().getFirst().getId();

            String pathParam = ApiExcelTestCases.resolve(tc.requestParameter()).replace("<productId>", productId);
            Response response = product.getProductById(pathParam);
            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> getProductDetailsNegativeCases() {return ApiExcelTestCases.forParameterGroup("PROD_DETAIL_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getProductDetailsNegativeCases")
    @DisplayName("View Product Details with invalid ID")
    @Tag("Positive")
    public void getProductDetailsNegativeTests(ApiTestCaseRow tc)
    {
        try{

            Product product = new Product();
            String pathParam = ApiExcelTestCases.resolve(tc.requestParameter());
            Response response = product.getProductById(pathParam);
            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> getProductSpecCases() {return ApiExcelTestCases.forParameterGroup("PROD_RELATED").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getProductSpecCases")
    @DisplayName("View Product Spec")
    @Tag("Positive")
    public void getProductSpecTests(ApiTestCaseRow tc)
    {
        try{

            Product product = new Product();
            String productId = product.getProducts().jsonPath().getObject(".", PaginatedProductResponse.class).getData().getFirst().getId();

            Response response = product.getRelatedProducts(productId);
            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

}