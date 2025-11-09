package util;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

import static core.DriverFactory.getDriver;

public class TakeScreenshotUtil {

    public static void takeScreenshot(String nomeTeste) throws IOException {

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        File diretorio = new File("target/screenshots/");
        if(!diretorio.exists()){
            diretorio.mkdir();
        }

        File destFile = new File(diretorio, nomeTeste + "_" + timestamp + ".png");
        File screenshot = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot.toPath(), destFile.toPath());
    }



}
