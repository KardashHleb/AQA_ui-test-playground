package com.example.aqa.tests;

import com.example.aqa.pages.UploadPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UploadTest extends BaseUiTest {

    @TempDir
    Path tempDir;

    @Test
    void fileIsAttachedWithBrowseInput() throws IOException {
        Path file = Files.writeString(tempDir.resolve("upload-test.txt"), "Hello from UI test");

        UploadPage page = new UploadPage(driver).open(BASE_URL);
        page.attachFile(file);

        assertTrue(page.waitForTextInFrame(file.getFileName().toString()));
    }
}
