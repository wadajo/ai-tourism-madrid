package application;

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
    public String searchTouristLodgings(@QueryParam("text") String searchText) {
        return service.searchTouristLodgingsInMadrid(searchText);
    }
}
