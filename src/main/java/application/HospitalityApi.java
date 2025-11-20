package application;

import io.smallrye.common.annotation.Blocking;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import service.HospitalityService;

@Path("/api/v1")
public class HospitalityApi {

    @Inject
    HospitalityService service;

    @GET
    @Path("/search")
    @Blocking
    public String searchTouristLodgings(@QueryParam("text") String searchText) {
        return service.searchTouristLodgingsInMadrid(searchText);
    }
}
