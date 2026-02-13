package ec.edu.ec.interfaces;

import java.util.List;

import ec.edu.ec.application.VehiculoService;
import ec.edu.ec.application.Representation.LinkDto;
import ec.edu.ec.application.Representation.VehiculoRepresentation;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("/vehiculos")
public class VehiculoResource {
    @Inject
    private VehiculoService vehiculoService;

    @Context
    private UriInfo uriInfo;

    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public List<VehiculoRepresentation> listarTodos(){
        List<VehiculoRepresentation> lista = vehiculoService.obtenerTodos();
        for(VehiculoRepresentation v : lista){
            construirLinks(v);
        }
        return lista;
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public VehiculoRepresentation obtenerPorId(@PathParam("id") Integer id){
        VehiculoRepresentation v = vehiculoService.obtenerPorId(id);
        construirLinks(v);
        return v;
    }

    @POST
    @Path("")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response crearVehiculo(VehiculoRepresentation vRepresentation){
        vehiculoService.crearVehiculo(vRepresentation);
        return Response.status(Response.Status.CREATED).entity(vRepresentation).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public void eliminarVehiculo(@PathParam("id") Integer id){
        vehiculoService.eliminarVehiculo(id);
    }
    private VehiculoRepresentation construirLinks(VehiculoRepresentation vRepresentation){
        String self = uriInfo.getBaseUriBuilder().path(VehiculoResource.class).path(String.valueOf(vRepresentation.id)).build().toString();
        vRepresentation.links = List.of(new LinkDto("self", self));
        return vRepresentation;
    }
}
