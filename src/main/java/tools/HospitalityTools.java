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

    @Tool
    public List<AlojamientoTuristicoRawDto> findAllHospitalityOptionsInMadrid() {
        return hospitalityClient.findAllLodgings();
    }
}
