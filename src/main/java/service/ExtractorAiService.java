package service;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
@SystemMessage("You are an assistant to obtain the type of tourist lodging in a structured response.")
public interface ExtractorAiService {

    @UserMessage("""
        Return the word in CAPITAL LETTERS if the search text includes any of these twelve categories:
            1 - APART_TURISTICO("Apartamento turístico");
            2 - APARTAMENTO_RURAL("Apartamento rural");
            3- CAMPING("Camping");
            4- CASA_HUESPEDES("Casa de huéspedes");
            5 - CASA_RURAL("Casa rural");
            6 - HOSTAL("Hostal");
            7 - HOSTERIAS("Hostería");
            8 - HOTEL("Hotel");
            9 - HOTEL_APART("Apart-hotel");
            10 - HOTEL_RURAL("Hotel rural");
            11 - PENSION("Pensión");
            12 - VIVIENDAS_TURISTICAS("Vivienda de uso turístico (Airbnb o sim)");
        For example, if the search text is:
        "Casas rurales"
        Then the call to the tool must include this parameter:
        (tipo: CASA_RURAL)
        """)
    @Tool("Extracts the lodging type from a search text")
    String extractLodgingType(String searchText);
}
