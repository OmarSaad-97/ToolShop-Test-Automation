package com.toolshop.api.tests;

import com.toolshop.api.base.BaseTest;
import com.toolshop.api.models.request.QueryRequest;
import com.toolshop.api.models.request.product.ProductQueryRequest;
import com.toolshop.api.models.response.BrandResponse;
import com.toolshop.api.models.response.category.CategoryResponse;
import com.toolshop.api.models.response.product.PaginatedProductResponse;
import com.toolshop.api.services.Brand;
import com.toolshop.api.services.Cart;
import com.toolshop.api.services.Category;
import com.toolshop.api.services.Product;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;


public class ProductServicesTests extends BaseTest {

    static Stream<TestCaseRow> filterProductCases() {return ExcelTestCases.forParameterGroup("PROD_FILTER").stream();}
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
    public void filterProductsTest(TestCaseRow tc)
    {
        try{

            String cell = ExcelTestCases.resolve(tc.requestParameter()).trim();
            if (cell.isEmpty() || cell.equalsIgnoreCase("none")) {
                Response response = new Product().searchProducts(null, null, null, null, null, null);
                TestResultRecorder.verifyStatus(tc, response);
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

            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<TestCaseRow> searchProductByQueryPositiveCases() {return ExcelTestCases.forParameterGroup("PROD_SEARCH_QUERY_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByQueryPositiveCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Positive")
    public void searchProductByQueryPositiveTests(TestCaseRow tc)
    {
        try{

            String[] parts = ExcelTestCases.resolve(tc.requestBody()).split("=", 2);
            String key = parts[0].trim();
            String value = parts[1].trim();


            Product product = new Product();
            Response response = product.searchProductsQuery(new QueryRequest(value,1));

            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> searchProductByQueryNegativeCases() {return ExcelTestCases.forParameterGroup("PROD_SEARCH_QUERY_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByQueryNegativeCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Negative")
    public void searchProductByQueryNegativeTests(TestCaseRow tc)
    {
        try{

            String value;
            Product product = new Product();
            if (!ExcelTestCases.resolve(tc.requestBody()).equals("None")) {
                String[] parts = ExcelTestCases.resolve(tc.requestBody()).split("=", 2);
                value = parts[1].trim();
                Response response = product.searchProductsQuery(new QueryRequest(value,1));
                TestResultRecorder.verifyStatus(tc, response);
            }
            else {
                Response response = product.searchProductsQuery(Map.of("page",1));
                TestResultRecorder.verifyStatus(tc, response);
            }

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }



    static Stream<TestCaseRow> searchProductByGETPositiveCases() {return ExcelTestCases.forParameterGroup("PROD_SEARCH_GET_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByGETPositiveCases")
    @DisplayName("Search Products by Valid Name using GET")
    @Tag("Positive")
    public void searchProductByGETPositiveTests(TestCaseRow tc)
    {
        try{

            String[] parts = ExcelTestCases.resolve(tc.requestBody()).split("=", 2);
            String key = parts[0].trim();
            String value = parts[1].trim();


            Product product = new Product();
            Response response = product.searchProductsQuery(value,1);

            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> searchProductByGETNegativeCases() {return ExcelTestCases.forParameterGroup("PROD_SEARCH_GET_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("searchProductByGETNegativeCases")
    @DisplayName("Search Products by Valid Name using GET")
    @Tag("Negative")
    public void searchProductByGETNegativeTests(TestCaseRow tc)
    {
        try{

            String value;
            Product product = new Product();
            if (!ExcelTestCases.resolve(tc.requestBody()).equals("None")) {
                String[] parts = ExcelTestCases.resolve(tc.requestBody()).split("=", 2);
                value = parts[1].trim();
                Response response = product.searchProductsQuery(new QueryRequest(value,1));
                TestResultRecorder.verifyStatus(tc, response);
            }
            else {
                Response response = product.searchProductsQuery("",1);
                TestResultRecorder.verifyStatus(tc, response);
            }

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }



    static Stream<TestCaseRow> getProductDetailsPositiveCases() {return ExcelTestCases.forParameterGroup("PROD_DETAIL_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getProductDetailsPositiveCases")
    @DisplayName("View Product Details with valid ID")
    @Tag("Positive")
    public void getProductDetailsPositiveTests(TestCaseRow tc)
    {
        try{

            Product product = new Product();
            String productId = product.getProducts().jsonPath().getObject(".", PaginatedProductResponse.class).getData().getFirst().getId();

            String pathParam = ExcelTestCases.resolve(tc.requestParameter()).replace("<productId>", productId);
            Response response = product.getProductById(pathParam);
            TestResultRecorder .verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> getProductDetailsNegativeCases() {return ExcelTestCases.forParameterGroup("PROD_DETAIL_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getProductDetailsNegativeCases")
    @DisplayName("View Product Details with invalid ID")
    @Tag("Positive")
    public void getProductDetailsNegativeTests(TestCaseRow tc)
    {
        try{

            Product product = new Product();
            String pathParam = ExcelTestCases.resolve(tc.requestParameter());
            Response response = product.getProductById(pathParam);
            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> getProductSpecCases() {return ExcelTestCases.forParameterGroup("PROD_RELATED").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getProductSpecCases")
    @DisplayName("View Product Spec")
    @Tag("Positive")
    public void getProductSpecTests(TestCaseRow tc)
    {
        try{

            Product product = new Product();
            String productId = product.getProducts().jsonPath().getObject(".", PaginatedProductResponse.class).getData().getFirst().getId();

            Response response = product.getRelatedProducts(productId);
            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

}