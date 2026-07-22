package com.orangehrm.runner;

import org.junit.runner.RunWith;



import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\features\\ValidateLogin.feature",
glue="steps",stepNotifications=true,
dryRun=true,
tags="@wip0204a")

public class RegRunner {
	

}
