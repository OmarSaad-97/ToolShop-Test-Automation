package com.toolshop.api.base;

import com.toolshop.utilities.testdata.ExcelResultWriter;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import org.junit.jupiter.api.AfterAll;

import java.util.stream.Stream;

public class BaseTest {

    @AfterAll
    static void writeResults() {
        ExcelResultWriter.write(TestResultRecorder.drain());
    }



}
