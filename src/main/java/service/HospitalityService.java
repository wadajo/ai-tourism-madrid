package service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;
import jakarta.enterprise.context.ApplicationScoped;
import tools.HospitalityTools;

@RegisterAiService
@SystemMessage("You are a helpful assistant to find tourist lodgings in the Community of Madrid")
@ApplicationScoped
public interface HospitalityService {

    @UserMessage("""
        Search for all lodgings that adjust to the requirements in {search}.
        Return the results in JSON format with non-null values only.
        """)
    @ToolBox(HospitalityTools.class)
    String searchHospitalityOptionsInMadrid(String search);
}
