package io.github.evisentin.wordpress.test.integration.wp72;

import io.github.evisentin.wordpress.test.integration.base.apache.BasicAuthApacheHttpClientIntegrationTest;

public class WordPress72BasicAuthApacheHttpClientIntegrationTest extends BasicAuthApacheHttpClientIntegrationTest {

    @Override
    public String getWordPressVersion() {
        return "7.2";
    }
}
