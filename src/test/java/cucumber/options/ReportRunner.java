package cucumber.options;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class ReportRunner {
	
	public static void generateReport() {

        File reportOutputDirectory = new File("target/masterthought-report");

        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add("target/cucumber.json");

        Configuration configuration =
                new Configuration(reportOutputDirectory, "APIFrameworkBDD");

        configuration.setBuildNumber("1");
        configuration.addClassifications("Environment", "QA");

        ReportBuilder reportBuilder =
                new ReportBuilder(jsonFiles, configuration);

        reportBuilder.generateReports();
    }

}
