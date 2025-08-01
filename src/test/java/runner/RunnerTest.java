package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import support.BaseSteps;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/resources"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        plugin = {"pretty", "json:target/reports/CucumberReport.json"},
        monochrome = true,
        dryRun = false,
        glue = {"steps", "support"},
        tags = "@integrado"
)
public class RunnerTest extends BaseSteps {}
