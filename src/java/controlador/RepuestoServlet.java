package controlador;

import dao.RepuestoDAO;
import modelo.Repuesto;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "RepuestoServlet", urlPatterns = {"/listar"})
public class RepuestoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String accion = request.getParameter("accion");

        if ("eliminar".equals(accion)) {

            int id = Integer.parseInt(request.getParameter("id"));

            RepuestoDAO dao = new RepuestoDAO();
            dao.eliminar(id);

            response.sendRedirect("listar");
            return;
        }

        RepuestoDAO dao = new RepuestoDAO();
        ArrayList<Repuesto> lista = dao.listar();

        System.out.println("Cantidad de registros: " + lista.size());

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Repuestos de Moto</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container mt-4'>");
        out.println("<h1 class='text-center'>CRUD Repuestos de Moto</h1>");

        out.println("<div class='text-center mb-4'>");
        out.println("<a href='agregar.jsp' class='btn btn-success'>Agregar Repuesto</a>");
        out.println("</div>");

        out.println("<div class='row'>");

        for (Repuesto r : lista) {

            out.println("<div class='col-md-4 mb-4'>");
            out.println("<div class='card'>");

            out.println("<img src='" + r.getImagen() + "' class='card-img-top'>");

            out.println("<div class='card-body'>");
            out.println("<h5>" + r.getNombre() + "</h5>");
            out.println("<p>Marca: " + r.getMarca() + "</p>");
            out.println("<p>Precio: ₡" + r.getPrecio() + "</p>");

            out.println("<a href='editar.jsp?id=" + r.getId() + "' class='btn btn-primary'>Editar</a>");

           out.println("<a href='listar?accion=eliminar&id="
        + r.getId()
        + "' class='btn btn-danger ms-2' "
        + "onclick=\"return confirm('¿Está seguro de eliminar este repuesto?')\">Eliminar</a>");

            out.println("</div>");
            out.println("</div>");
            out.println("</div>");
        }

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");

        RepuestoDAO dao = new RepuestoDAO();

        if ("agregar".equals(accion)) {

            String nombre = request.getParameter("nombre");
            String marca = request.getParameter("marca");
            String imagen = request.getParameter("imagen");

            if (nombre == null || nombre.trim().isEmpty()) {
                response.getWriter().println("El nombre es obligatorio.");
                return;
            }

            if (marca == null || marca.trim().isEmpty()) {
                response.getWriter().println("La marca es obligatoria.");
                return;
            }

            if (imagen == null || imagen.trim().isEmpty()) {
                response.getWriter().println("La imagen es obligatoria.");
                return;
            }

            double precio = Double.parseDouble(request.getParameter("precio"));

            if (precio <= 0) {
                response.getWriter().println("El precio debe ser mayor que 0.");
                return;
            }

            Repuesto r = new Repuesto();

            r.setNombre(nombre);
            r.setMarca(marca);
            r.setPrecio(precio);
            r.setImagen(imagen);

            boolean agregado = dao.agregar(r);

            if (agregado) {
                response.sendRedirect("listar");
            } else {
                response.getWriter().println("Error al agregar el repuesto.");
            }

        } else {

            int id = Integer.parseInt(request.getParameter("id"));

            String nombre = request.getParameter("nombre");
            String marca = request.getParameter("marca");
            String imagen = request.getParameter("imagen");

            if (nombre == null || nombre.trim().isEmpty()) {
                response.getWriter().println("El nombre es obligatorio.");
                return;
            }

            if (marca == null || marca.trim().isEmpty()) {
                response.getWriter().println("La marca es obligatoria.");
                return;
            }

            if (imagen == null || imagen.trim().isEmpty()) {
                response.getWriter().println("La imagen es obligatoria.");
                return;
            }

            double precio = Double.parseDouble(request.getParameter("precio"));

            if (precio <= 0) {
                response.getWriter().println("El precio debe ser mayor que 0.");
                return;
            }

            Repuesto r = new Repuesto();

            r.setId(id);
            r.setNombre(nombre);
            r.setMarca(marca);
            r.setPrecio(precio);
            r.setImagen(imagen);

            boolean actualizado = dao.actualizar(r);

            if (actualizado) {
                response.sendRedirect("listar");
            } else {
                response.getWriter().println("Error al actualizar el repuesto.");
            }
        }
    }
}