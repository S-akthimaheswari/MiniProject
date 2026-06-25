package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.*;

public class OrangeHRMTest extends BaseTest {

    @Test
    public void fullFlowTest() {

        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        JobPage job = new JobPage(driver);
        job.addJob("Test Engineer");
        job.deleteJob("Test Engineer");

        LocationPage loc = new LocationPage(driver);
        loc.addLocation();
        loc.deleteLocation("Sakthi");

        SkillsPage skill = new SkillsPage(driver);
        skill.addSkill("Testing Demo");
        skill.deleteSkill("Testing Demo");
    }
}