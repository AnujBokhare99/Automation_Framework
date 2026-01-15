package com.flipkart.automation.tests.search;

import com.flipkart.automation.pages.HomePage;
import com.flipkart.automation.pages.SearchResultsPage;
import com.flipkart.automation.tests.base.BaseTest;
import com.flipkart.automation.utils.TestDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class SearchTests extends BaseTest {

    @Test(dataProvider = "products", dataProviderClass = TestDataProviders.class)
    public void search_should_show_results(Map<String, Object> data) {
        String query = String.valueOf(data.get("query"));
        SearchResultsPage results = new HomePage().search(query);

        String title = results.getResultsTitle();
        Assert.assertTrue(title != null, "Results title should not be null");
    }

    @Test
    public void search_empty_query_should_not_crash() {
        SearchResultsPage results = new HomePage().search("");
        Assert.assertNotNull(results, "Results page object should be created even for empty query");
    }
}