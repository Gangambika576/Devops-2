package myapp;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AppTest {

    @Test
    public void testAddition() {
        Calculator calc = new Calculator();
        int result = calc.add(5, 5);
        // TestNG uses (actual, expected)
        Assert.assertEquals(result, 10, "The addition logic failed!");
    }
}