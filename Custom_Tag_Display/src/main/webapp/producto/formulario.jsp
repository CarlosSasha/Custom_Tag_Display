<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c"%>



<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Producto</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<script src="https://code.jquery.com/jquery-3.7.1.min.js"
	integrity="sha256-/JqT3SQfawRcv/BIHPThkBvs0OEvtFFmqPF/lYI/Cxo="
	crossorigin="anonymous"></script>

<script type="text/javascript"
	src="https://cdn.jsdelivr.net/npm/jquery-validation@1.19.5/dist/jquery.validate.min.js"></script>
</head>
</head>
<body>

	<div class="container">
		<div class="col-md-6 mx-auto">
			<div class="card shadow-sm">
				<div class="card-header bg-primary text-white">
					<h5 class="mb-0">

						<c:choose>
							<c:when test="${producto.idProducto == 0}">
            				Registro de Producto
         					</c:when>

							<c:otherwise>
            				Actualizacion de Producto
         					</c:otherwise>
						</c:choose>

					</h5>
				</div>

				<div class="card-body">

					<form action="producto" method="post">
						<input type="hidden" name="id" value="${producto.idProducto }" />

						<div class="mb-3">
							<label class="form-label">Nombre</label> <input type="text"
								name="nombre" class="form-control" value="${producto.nombre }"
								required>
						</div>


						<div class="mb-3">
							<label class="form-label">Categoria</label>

							<%-- 🛑 PRUEBA DE EXISTENCIA DE LA LISTA 🛑 --%>
							<p style="color: red;">¿La lista existe? Tamaño:
								${categorias.size()}</p>
							<%-- Si ves "Tamaño: 0" o un número mayor, la lista está llegando. --%>
							<%-- Si ves un error de EL o la etiqueta ${...} impresa, no está llegando. --%>

							<select class="form-select" name="idCategoria">

								<c:forEach var="categoria" items="${categorias}">
								
									<option value="${categoria.idCategoria}"
										<c:if test="${categoria.idCategoria == producto.categoria.idCategoria }">selected</c:if>>
										${categoria.nombre}</option>
								</c:forEach>
							</select><br>
						</div>

						<div class="mb-3">
							<label class="form-label">Precio Compra</label> <input
								type="number" name="precioCompra" class="form-control"
								value="${producto.precioCompra }" required>
						</div>

						<div class="mb-3">
							<label class="form-label">Precio Venta</label> <input
								type="number" name="precioVenta" class="form-control"
								value="${producto.precioVenta }" required>
						</div>

						<div class="mb-3">
							<label class="form-label">Stock</label> <input type="number"
								name="stock" class="form-control" value="${producto.stock }"
								required>
						</div>

						<div class="mb-3">
							<label class="form-label">Estado</label> <select
								class="form-select" aria-label="Default select example"
								name="estado">

								<option value="REGISTRADO"
									${estado == 'REGISTRADO' ? 'selected' : '' }>Registrado</option>
								<option value="ELIMINADO"
									<c:if test="${estado == 'ELIMINADO' }">selected</c:if>>Eliminado</option>
								<option value="PENDIENTE">PENDIENTE</option>

							</select><br>
						</div>



						<div class="d-flex justify-content-between">
							<a href="producto" class="btn btn-secondary">Cancelar</a>
							<button type="submit" class="btn btn-success">Guardar</button>
						</div>

					</form>
				</div>
			</div>
		</div>



	</div>



	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
		crossorigin="anonymous"></script>
</body>
</html>