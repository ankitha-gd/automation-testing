package stepdefinitions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings ("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/feature with tags", glue = {"step defn"}, tags = "@run")
public class Tags {

}
