package selenium_Automation_project;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Classa {

    @Test
    public void testAddition() {
        int a = 5;
        int b = 3;
        int result = a + b;

        System.out.println("Result: " + result);

        // Assertion
        Assert.assertEquals(result, 8);
    }
}