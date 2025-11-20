package service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import tools.HospitalityTools;

@RegisterAiService(tools = {HospitalityTools.class, ExtractorAiService.class})
@SystemMessage("""
    You are a helpful assistant to find tourist lodgings in the Community of Madrid
    Return the results in JSON format with non-null values only.
    As the first line of the response, please include a summary with the count of lodgings found and the current date.
    """)
public interface HospitalityService {


    @UserMessage("""
        Search for all lodgings in the Community of Madrid that adjust to the requirements in this search text: {searchText}.
        """)
    String searchTouristLodgingsInMadrid(String searchText);
}
