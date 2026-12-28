package com.toolshop.utilities.screenshot;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Supplier;

public final class ScreenshotOnFailure implements TestExecutionExceptionHandler {

    private final Supplier<WebDriver> driverSupplier;

    public ScreenshotOnFailure(Supplier<WebDriver> driverSupplier) {
        this.driverSupplier = driverSupplier;
    }

    @Override
    public void handleTestExecutionException(@NonNull ExtensionContext context, @NonNull Throwable throwable) throws Throwable {
        // Runs before @AfterEach, so the browser is still open here

        //Check if the Browser driver implements TakesScreenshot interface.
        WebDriver driver = driverSupplier.get();
        if (driver instanceof TakesScreenshot ts) {
            saveScreenshot(context,ts);
        }

        // Rethrow so the test still fails
        throw throwable;
    }

    private void saveScreenshot(ExtensionContext context,TakesScreenshot ts) {

        WebDriver driver = driverSupplier.get();
        //Capture the screenshot in a temporary file
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        //Get the local date and time
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        //Get the test name from the @Test and replace any special characters
        //^ at the start negates the set, so it means "anything not in this list."
        String testName = context.getDisplayName().replaceAll("[^a-zA-Z0-9_-]", "_");

        //create the destination path with screenshot name
        Path destination = Paths.get(System.getProperty("user.dir"),"docs",
                "screenshots", testName + "_" + timestamp + ".png");

        try {

            //create the screenshot directory
            Files.createDirectories(destination.getParent());
            //copy from the temp directory to destination
            Files.copy(source.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //System.out.println("\n A screenshot was saved for the failed test. \n");

    }
}
