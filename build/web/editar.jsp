<%@ page import="java.sql.*" %>
<%@ page import="dao.RepuestoDAO" %>
<%@ page import="modelo.Repuesto" %>

<%
    String idParam = request.getParameter("id");
    if (idParam != null) {
        int id = Integer.parseInt(idParam);
        RepuestoDAO dao = new RepuestoDAO();
        Repuesto repuesto = dao.buscar(id);

        if (repuesto != null) {
%>
            <h2>Editar Repuesto</h2>
            <form action="listar" method="post">
                <input type="hidden" name="id" value="<%= repuesto.getId() %>" />
                <div>
                    <label for="nombre">Nombre:</label>
                    <input type="text" id="nombre" name="nombre" value="<%= repuesto.getNombre() %>" required />
                </div>
                <div>
                    <label for="marca">Marca:</label>
                    <input type="text" id="marca" name="marca" value="<%= repuesto.getMarca() %>" required />
                </div>
                <div>
                    <label for="precio">Precio:</label>
                    <input type="number" step="0.01" id="precio" name="precio" value="<%= repuesto.getPrecio() %>" required />
                </div>
                <div>
                    <label for="imagen">Imagen URL:</label>
                    <input type="text" id="imagen" name="imagen" value="<%= repuesto.getImagen() %>" required />
                </div>
                <button type="submit">Actualizar</button>
            </form>
<%        
        } else { 
%>
            <p>Repuesto no encontrado.</p>
<%        
        } 
    } else { // <-- AQUÍ ESTABA EL ERROR: Ahora la llave queda correctamente dentro de Java
%>
        <p>ID no proporcionado.</p>
        <a href="listar">Volver a la lista de repuestos</a>
<% 
    } 
%>