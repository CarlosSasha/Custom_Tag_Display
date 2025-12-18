<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>


<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="/WEB-INF/tlds/cibertec.tld" prefix="ct"%>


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

<!-- Dependencias de Display1 -->
<!--  
<link rel="stylesheet" href="/DataTables/datatables.css" />
<script src="/DataTables/datatables.js"></script>-->

<link rel="stylesheet" href="https://cdn.datatables.net/1.13.7/css/jquery.dataTables.min.css" />
<script src="https://cdn.datatables.net/1.13.7/js/jquery.dataTables.min.js"></script>

</head>
<body>

	<div class="container">

		<div class="d-flex justify-content-between align-items-center mb-4">
			<h2 class="fw-bold">Producto</h2>
			<a href="producto?accion=nuevo" class="btn btn-primary"> <i
				class="bi bi-plus-circle"></i> Agregar Producto
			</a>
		</div>


		<div class="d-flex justify-content-between align-items-center mb-4">

			<form action="producto" method="get">
				<div class="row">

					<div class="col">
						<select class="form-select" name="tipoBusqueda">
							<option selected value="nombre">Nombre</option>
							<option value="categoria">Categoría</option>

						</select> <input type="hidden" value="Listar" name="accion">
					</div>



					<div class="col">
						<div class="mb-3">
							<input type="text" class="form-control" name="valorBusqueda"><br>
						</div>

					</div>

					<div class="col">
						<div class="mb-3">
							<button type="submit" class="btn btn-info">Buscar</button>

						</div>

					</div>
				</div>

			</form>
		</div>

		<div class="card shadow-sm">
			<div class="card-body">

				<div class="table-responsive">
					<table class="table table-striped table-hover align-middle">
						<thead class="table-dark">
							<tr>
								<th>ID</th>
								<th>Nombre</th>

								<th>Categoria</th>

								<th>Precio Compra</th>
								<th>Precio Venta</th>
								<th>Stock</th>
								<th>Estado</th>
								<th>Fecha Creación</th>
								<th>Fecha Modificación</th>

								<th class="text-center">Acciones</th>
							</tr>
						</thead>

						<tbody>

							<c:if test="${not empty lista}">
								<c:forEach var="producto" items="${lista}">

									<tr>
										<td>${producto.idProducto}</td>
										<td>${producto.nombre}</td>

										<td>${producto.categoria.nombre}</td>

										<td>${producto.precioCompra}</td>
										<td>${producto.precioVenta}</td>
										<td>${producto.stock}</td>
										<td>${producto.estado}</td>
										<td>${producto.fechaCreacion}</td>
										<td>${producto.fechaModificacion}</td>

										<td class="text-center"><a
											href="producto?accion=editar&id=${producto.idProducto }"
											class="btn btn-sm btn-warning me-2"> Editar </a> <a
											href="producto?accion=eliminar&id=${producto.idProducto }%>"
											class="btn btn-sm btn-danger"
											onclick="return confirm('¿Eliminar este Curso?');">
												Eliminar </a></td>
									</tr>

								</c:forEach>
							</c:if>

							<c:if test="${empty lista }">

								<tr>
									<td colspan="5" class="text-center text-muted">No hay
										producto registradas.</td>
								</tr>

							</c:if>



						</tbody>

					</table>
				</div>

			</div>
		</div>
		
		<br><br>

		<!-- DataTable -->
		<div class="card shadow-sm">
			<div class="card-body">

				<div class="table-responsive">
					<table class="table table-striped table-hover align-middle"
						id="tblProductos">
						<thead class="table-dark">
							<tr>
								<th>ID</th>
								<th>Nombre</th>

								<th>Categoria</th>

								<th>Precio Compra</th>
								<th>Precio Venta</th>
								<th>Stock</th>
								<th>Estado</th>
								<th>Fecha Creación</th>
								<th>Fecha Modificación</th>

								<th class="text-center">Acciones</th>
							</tr>
						</thead>

						<tbody>

							<c:if test="${not empty lista}">
								<c:forEach var="producto" items="${lista}">

									<tr>
										<td>${producto.idProducto}</td>
										<td>${producto.nombre}</td>

										<td>${producto.categoria.nombre}</td>

										<td>${producto.precioCompra}</td>
										<td>${producto.precioVenta}</td>
										<td>${producto.stock}</td>
										<td>${producto.estado}</td>
										<td>${producto.fechaCreacion}</td>
										<td>${producto.fechaModificacion}</td>

										<td class="text-center"><a
											href="producto?accion=editar&id=${producto.idProducto }"
											class="btn btn-sm btn-warning me-2"> Editar </a> <a
											href="producto?accion=eliminar&id=${producto.idProducto }%>"
											class="btn btn-sm btn-danger"
											onclick="return confirm('¿Eliminar este Curso?');">
												Eliminar </a></td>
									</tr>

								</c:forEach>
							</c:if>

							<c:if test="${empty lista }">

								<tr>
									<td colspan="5" class="text-center text-muted">No hay
										producto registradas.</td>
								</tr>

							</c:if>



						</tbody>

					</table>
				</div>

			</div>
		</div>

		<!-- Uso de Tags -->
		<ct:saludo />
		<ct:tipoCambio tipoCambio="3.40" montoSoles="2800" />
	</div>

	<!-- Scrip para  -->
	<script type="text/javascript">
	$(document).ready(function(){
		console.log("DOM listo.");
		$('#tblProductos').DataTable();
	
	 })
	
	
	</script>


	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
		crossorigin="anonymous"></script>

</body>
</html>