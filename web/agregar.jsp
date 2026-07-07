<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Agregar Repuesto</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-5">
    <h2>Agregar Repuesto</h2>

   <form action="listar" method="post">

    <input type="hidden" name="accion" value="agregar">
        <div class="mb-3">
            <label>Nombre</label>
           <input type="text" name="nombre" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Marca</label>
            <input type="text" name="marca" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Precio</label>
            <input type="number" step="0.01" name="precio" class="form-control" min="1" required>
        </div>

        <div class="mb-3">
            <label>URL Imagen</label>
            <input type="text" name="imagen" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-success">
            Guardar
        </button>

        <a href="listar" class="btn btn-secondary">
            Volver
        </a>

    </form>
</div>

</body>
</html>