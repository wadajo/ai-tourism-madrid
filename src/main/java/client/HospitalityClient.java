package client;

import client.dto.AlojamientoTuristicoRawDto;
import io.smallrye.graphql.client.typesafe.api.GraphQLClientApi;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Query;
import org.jspecify.annotations.Nullable;

import java.util.List;

@GraphQLClientApi(endpoint = "http://localhost:8080/graphql")
public interface HospitalityClient {

    @Query("alojamientosTuristicos")
    List<AlojamientoTuristicoRawDto> findAllLodgings(@Nullable @Name("tipo") String type);

}
