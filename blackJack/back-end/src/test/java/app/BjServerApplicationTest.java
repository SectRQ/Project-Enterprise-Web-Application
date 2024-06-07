package app;

/**
 * Ali
 *
 * Test voor de main spring boot application
 */

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.sql.SQLOutput;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Deze test of de main class (BjServerApplication) goed kan koppelen met de database (oege server)
 */
@SpringBootTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:mysql://oege.ie.hva.nl:3306/zalia19",
        "spring.datasource.username=alia19",
        "spring.datasource.password=zNZqKxNCCdAEsZc3"
})
class BjServerApplicationTest {

    @Autowired
    BjServerApplication application = null;

    /**
     * Deze test of de applicatie goed wordt geladen
     */
    @Test
    void applicationLoads(){
        assertNotNull(application);
        System.out.println("Application ran");
    }

    /**
     * Deze test of error handeling wordt gegeven als er fout in de code zit
     */
    @Test
    public void jUnitHasBeenConfigured(){
        // Test of JUnit correct is geconfigureerd door te controleren of een bepaalde uitzondering wordt gegenereerd

        assertThrows(RuntimeException.class, () -> {
            // Probeer een operatie uit te voeren die een RuntimeException zou moeten veroorzaken
            int a = 0;
            int b = 1 / a; // Dit zou een ArithmeticException veroorzaken vanwege de deling door nul
        });
    }

}