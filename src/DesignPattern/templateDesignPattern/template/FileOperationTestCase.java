package DesignPattern.templateDesignPattern.template;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileOperationTestCase extends TestCase {

    Path file = null;
    Path directory = Path.of(
            "S:\\LLD\\LLDTopics\\src\\DesignPattern\\templateDesignPattern\\temp"
    );


    @Override
    protected void setUp() throws Exception{
        file = Files.createTempFile(directory,"test", ".txt");
        System.out.println("File is created : " + file);
    }

    @Override
    protected void execute() throws IOException {
        Files.writeString(file, "Hello Brother");
        String content = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);

        verify(content.equals("Hello Brother"),  "File Operation Fail");
    }

    @Override
    protected void tearDown() throws IOException {
        if(file != null) {
            Files.deleteIfExists(file);
        }
        System.out.println("Temporary file Deleted Successfully");
    }


}
