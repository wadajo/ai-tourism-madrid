package tools;

import client.HospitalityClient;
import client.dto.AlojamientoTuristicoRawDto;
import client.dto.enums.TipoAlojamiento;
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

    @Tool(value = "This method returns a list of tourist lodgings in the Community of Madrid, optionally filtered by type (e.g.=HOTEL).",
    name = "findLodgingsUsingOfficialSite")
    public List<AlojamientoTuristicoRawDto> findLodgingsUsingOfficialSite(@P(value = "Type of lodging (e.g.=HOTEL)", required = false) @Nullable TipoAlojamiento type) {
        Log.info("Calling HospitalityTools findLodgingsUsingOfficialSite");
        return hospitalityClient.findAllTouristLodgings(type);
    }
}
