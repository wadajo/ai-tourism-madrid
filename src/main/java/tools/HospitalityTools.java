package tools;

import client.HospitalityClient;
import client.dto.AlojamientoTuristicoRawDto;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jspecify.annotations.Nullable;

import java.util.List;

@ApplicationScoped
public class HospitalityTools {

    @Inject
    HospitalityClient hospitalityClient;

    @Tool("This method returns a list of hospitality options in the Community of Madrid, optionally filtered by type (e.g.=HOTEL).")
    public List<AlojamientoTuristicoRawDto> findAllHospitalityOptionsInMadrid(@P(value = "Type of lodging (e.g.=HOTEL)", required = false) @Nullable String type) {
        Log.info("Calling HospitalityTools findAllHospitalityOptionsInMadrid");
        return hospitalityClient.findAllLodgings(type);
    }
}
