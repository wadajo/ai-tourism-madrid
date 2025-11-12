package application;

import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import picocli.CommandLine;
import service.HospitalityService;

@CommandLine.Command(name = "tourism", mixinStandardHelpOptions = true)
public class HospitalityCommand implements Runnable {

    @CommandLine.Parameters(paramLabel = "<search>", defaultValue = "campings",
        description = "The search text for the model to use in the database.")
    String text;

    @Inject
    HospitalityService service;

    @Override
    public void run() {
        Log.info(service.searchHospitalityOptionsInMadrid(text));
    }
}
