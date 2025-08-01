package support;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        BaseSteps.iniciarDriver();
    }

    @After
    public void tearDown() {
        BaseSteps.encerrarDriver();
    }
}
