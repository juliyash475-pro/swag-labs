package com.banco.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.banco.stepdefinitions",
        "com.banco.stepdefinitions.hook"
    },
    plugin = {
        "pretty",
        "summary",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json"
    },
    snippets = CucumberOptions.SnippetType.CAMELCASE,
    monochrome = true
)
public class TestRunnerCompra {}
