package com.toolshop.api.base;

import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.testdata.ApiExcelResultWriter;
import com.toolshop.utilities.testdata.ApiTestResultRecorder;
import org.junit.jupiter.api.AfterAll;

import java.nio.file.Path;

public abstract class BaseApiTest {

    @AfterAll
    static void writeResults() {
        ApiExcelResultWriter.write(ApiTestResultRecorder.drain());
    }



}
