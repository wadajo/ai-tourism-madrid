package client;

import client.dto.AlojamientoTuristicoRawDto;
import io.smallrye.graphql.client.typesafe.api.GraphQLClientApi;
import org.eclipse.microprofile.graphql.Query;

import java.util.List;

@GraphQLClientApi(configKey = "turismomadrid")
public interface HospitalityClient {

    @Query("alojamientosTuristicos")
    List<AlojamientoTuristicoRawDto> findAllLodgings();

}
