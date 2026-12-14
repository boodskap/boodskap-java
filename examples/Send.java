// SPDX-License-Identifier: Apache-2.0
/*
 * Sends one reading every five seconds. Run it unchanged (Java 11 or newer):
 *
 *   BOODSKAP_SPACE=<your Space address> BOODSKAP_TOKEN=<your Thing's token> java -cp boodskap.jar Send.java
 */
import boodskap.Boodskap;
import boodskap.Client;
import boodskap.Options;
import java.util.Arrays;
import java.util.Map;

public class Send {
    public static void main(String[] args) throws InterruptedException {
        Client thing = Boodskap.connect(System.getenv("BOODSKAP_SPACE"), System.getenv("BOODSKAP_TOKEN"),
            new Options().onProblem(error -> System.out.println("Not sent: " + error.getMessage())));
        // A button on a Board: say what was asked, and the Board says "Done".
        thing.onCommand(command -> System.out.println("asked " + command.name() + " " + command.value()));
        while (true) {
            double temperature = Math.round((20 + Math.random() * 5) * 10) / 10.0;
            thing.send(Map.of("temperature", temperature));
            System.out.println("queued " + temperature);
            if (Arrays.asList(args).contains("--once")) break;
            Thread.sleep(5000);
        }
        thing.flush();
        thing.close();
    }
}
