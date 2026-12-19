package com.stv.bdd;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features",
        glue = "com.stv.bdd",
        plugin = "pretty"
)
public class CucumberTest extends AbstractTestNGCucumberTests {
}
