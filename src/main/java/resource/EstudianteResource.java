package resource;

import dao.EstudianteDAO;
import model.Estudiante;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/*
 * Author: Kevin Suasnavas
 * Fecha: 5-12-2025
 * Version: 1.0
 * Descripción: Recurso REST que expone los endpoints para gestionar estudiantes.
 * Implementa operaciones CRUD y validación de cédula ecuatoriana.
 */

@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();

    /*
     * Endpoint GET para obtener todos los estudiantes.
     * @return Response con la lista de estudiantes en formato JSON.
     */

    @GET
    public Response getAll() {
        List<Estudiante> estudiantes = estudianteDAO.getAll();
        return Response.ok(estudiantes).build();
    }

    /*
     * Endpoint GET para obtener un estudiante por su cédula.
     * @param cedula Parámetro de ruta que define la cédula del estudiante.
     * @return Response con el estudiante encontrado o error 404.
     */

    @GET
    @Path("/{cedula}")
    public Response getByCedula(@PathParam("cedula") String cedula) {
        Estudiante estudiante = estudianteDAO.getByCedula(cedula);
        if (estudiante != null) {
            return Response.ok(estudiante).build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Estudiante no encontrado").build();
    }

    /*
     * Endpoint POST para crear un nuevo estudiante.
     * @param estudiante Parámetro en el cuerpo de la solicitud con los datos del estudiante.
     * @return Response con el estudiante creado o error de validación.
     */

    @POST
    public Response create(Estudiante estudiante) {
        if (!validarCedulaEcuatoriana(estudiante.getCedula())) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Cédula ecuatoriana inválida").build();
        }

        if (estudiante.getNombre() == null || estudiante.getCorreo() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Nombre y correo son obligatorios").build();
        }

        boolean creado = estudianteDAO.create(estudiante);
        if (creado) {
            return Response.status(Response.Status.CREATED)
                    .entity(estudiante).build();
        }
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Error al crear estudiante").build();
    }

    /*
     * Endpoint PUT para actualizar un estudiante existente.
     * @param cedula Parámetro de ruta que define la cédula del estudiante a actualizar.
     * @param estudiante Parámetro en el cuerpo con los nuevos datos.
     * @return Response con el estudiante actualizado o error 404.
     */

    @PUT
    @Path("/{cedula}")
    public Response update(@PathParam("cedula") String cedula, Estudiante estudiante) {
        estudiante.setCedula(cedula);

        boolean actualizado = estudianteDAO.update(estudiante);
        if (actualizado) {
            return Response.ok(estudiante).build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Estudiante no encontrado").build();
    }

    /*
     * Endpoint DELETE para eliminar un estudiante.
     * @param cedula Parámetro de ruta que define la cédula del estudiante a eliminar.
     * @return Response confirmando la eliminación o error 404.
     */

    @DELETE
    @Path("/{cedula}")
    public Response delete(@PathParam("cedula") String cedula) {
        boolean eliminado = estudianteDAO.delete(cedula);
        if (eliminado) {
            return Response.ok("Estudiante eliminado").build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Estudiante no encontrado").build();
    }

    /*
     * Endpoint PUT para activar un estudiante.
     * @param cedula Parámetro de ruta que define la cédula del estudiante.
     * @return Response confirmando la activación o error 404.
     */

    @PUT
    @Path("/{cedula}/activar")
    public Response activar(@PathParam("cedula") String cedula) {
        boolean actualizado = estudianteDAO.toggleActivo(cedula, true);
        if (actualizado) {
            return Response.ok("Estudiante activado").build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Estudiante no encontrado").build();
    }

    /*
     * Endpoint PUT para desactivar un estudiante.
     * @param cedula Parámetro de ruta que define la cédula del estudiante.
     * @return Response confirmando la desactivación o error 404.
     */

    @PUT
    @Path("/{cedula}/desactivar")
    public Response desactivar(@PathParam("cedula") String cedula) {
        boolean actualizado = estudianteDAO.toggleActivo(cedula, false);
        if (actualizado) {
            return Response.ok("Estudiante desactivado").build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Estudiante no encontrado").build();
    }

    /*
     * Método privado para validar una cédula ecuatoriana.
     * @param cedula Parámetro que define la cédula a validar.
     * @return boolean true si la cédula es válida, false en caso contrario.
     */

    private boolean validarCedulaEcuatoriana(String cedula) {
        if (cedula == null || cedula.length() != 10) {
            return false;
        }

        if (!cedula.matches("\\d{10}")) {
            return false;
        }

        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int verificador = Integer.parseInt(cedula.substring(9, 10));
        int suma = 0;

        for (int i = 0; i < 9; i++) {
            int valor = Integer.parseInt(cedula.substring(i, i + 1)) * coeficientes[i];
            suma += (valor > 9) ? valor - 9 : valor;
        }

        int digitoCalculado = (suma % 10 == 0) ? 0 : 10 - (suma % 10);

        return digitoCalculado == verificador;
    }
}
