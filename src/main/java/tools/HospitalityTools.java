package tools;

import client.HospitalityClient;
import client.dto.AlojamientoTuristicoRawDto;
import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class HospitalityTools {

    @Inject
    HospitalityClient hospitalityClient;

    @Tool("This method returns the full list of hospitality options in all the cities of the Community of Madrid")
    public List<AlojamientoTuristicoRawDto> findAllHospitalityOptionsInMadrid() {
        return hospitalityClient.findAllLodgings();
    }
}
