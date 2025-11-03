package com.banco.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.banco.stepdefinitions", "com.banco.hooks"},
    plugin = {"pretty"},
    snippets = CucumberOptions.SnippetType.CAMELCASE,
    monochrome = true
)
public class TestRunnerCompra {}
