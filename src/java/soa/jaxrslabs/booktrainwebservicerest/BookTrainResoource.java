package soa.jaxrslabs.booktrainwebservicerest;

import java.util.List;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

@Produces("application/xml")
public class BookTrainResoource {

    @POST
    public Response createBookTrain(
            @QueryParam("numTrain") String numTrain,
            @QueryParam("numberPlaces") int numberPlaces) {

        Train currentTrain = null;
        for (Train current : BookTrainBD.getTrains()) {
            if (current.getNumTrain().equals(numTrain)) {
                currentTrain = current;
            }
        }

        if (currentTrain == null) {
            return Response
                    .status(Status.NO_CONTENT)
                    .build();
        }

        BookTrain newBookTrain = new BookTrain();
        newBookTrain.setNumberPlaces(numberPlaces);
        newBookTrain.setCurrentTrain(currentTrain);
        newBookTrain.setNumBook(Long.toString(System.currentTimeMillis()));

        BookTrainBD.getBookTrains().add(newBookTrain);

        return Response
                .status(Status.OK)
                .entity(newBookTrain.getNumBook())
                .build();
    }

    @GET
    public Response getBookTrains() {
        System.out.println("getBookTrains");

        GenericEntity<List<BookTrain>> entity = new GenericEntity<List<BookTrain>>(BookTrainBD.getBookTrains()) {};
        return Response
                .status(Status.OK)
                .entity(entity)
                .build();
    }

    @GET
    @Path("{id}")
    public Response getBookTrain(@PathParam("id") String bookNumber) {
        List<BookTrain> bookTrains = BookTrainBD.getBookTrains();

        for (BookTrain current : bookTrains) {
            if (current.getNumBook().equals(bookNumber)) {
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

    @DELETE
    @Path("{id}")
    public Response removeBookTrain(@PathParam("id") String bookNumber) {
        BookTrain currentBookTrain = null;
        for (BookTrain current : BookTrainBD.getBookTrains()) {
            if (current.getNumBook().equals(bookNumber)) {
                currentBookTrain = current;
            }
        }

        if (currentBookTrain != null) {
            BookTrainBD.getBookTrains().remove(currentBookTrain);
        }

        return Response.status(Status.ACCEPTED).build();
    }
}