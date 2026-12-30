package soa.jaxrslabs.booktrainwebservicerest;

import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

@Path("/trains")
@Produces("application/xml")
public class TrainResource {

    public TrainResource() {
    }

    @GET
    public Response getTrains() {
        System.out.println("getTrains");

        GenericEntity<List<Train>> entity = new GenericEntity<List<Train>>(BookTrainBD.getTrains()) {};
        return Response
                .status(Status.OK)
                .entity(entity)
                .build();
    }

    @GET
    @Path("numTrain-{id}")
    public Response getTrain(@PathParam("id") String numTrain) {
        System.out.println("getTrain");

        for (Train current : BookTrainBD.getTrains()) {
            if (numTrain.equals(current.getNumTrain())) {
                return Response
                        .status(Status.OK)
                        .entity(current)
                        .build();
            }
        }

        return Response
                .status(Status.NO_CONTENT)
                .build();
    }

    @GET
    @Path("/search")
    public Response searchTrainsByCriteria(
            @QueryParam("departure") String departure,
            @QueryParam("arrival") String arrival,
            @QueryParam("arrivalhour") String arrivalHour) {

        System.out.println("searchTrainsByCriteria");

        List<Train> result = new ArrayList<>(BookTrainBD.getTrains().subList(0, 2));
        GenericEntity<List<Train>> entity = new GenericEntity<List<Train>>(result) {};

        return Response
                .status(Status.OK)
                .entity(entity)
                .build();
    }

    @Path("/booktrains")
    public BookTrainResoource getBookTrainResource() {
        return new BookTrainResoource();
    }
}