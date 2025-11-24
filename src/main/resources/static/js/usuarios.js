// Call the dataTables jQuery plugin

//esta funcion se carga cuando se incialzia la pagina
$(document).ready(function () {
  cargarUsuarios();
  $("#usuarios").DataTable();

  actualizarEmailUsuario();
});

function actualizarEmailUsuario(){
  document.getElementById('txt-email-usuario').outerHTML = localStorage.email
}

async function cargarUsuarios() {
  //este url de fetch viene de mi controlador de usuarios, para traer la lista de usuarios (ArrayList<>() de java)
  const response = await fetch("api/usuarios", {
    method: "GET", headers: getHeaders()
  });

  //mi listado de usuarios
  const data = await response.json();
  console.log(data);

  //para crear mi llenado dinamico de usuarios en mi tabla

  //para cada usuario de mi "data" (usuarios)
  let listadoHTML = "";

  for (let usuario of data) {
    let botonEliminar =
      '<a href="#" onclick = "eliminarUsuario('+usuario.id+')"  class="btn btn-danger btn-circle"><i class="fas fa-trash"></i></a>';
    let telefonoTexto =  usuario.telefono == null ? '-': usuario.telefono 
    let usuarioHTML =
      "<tr><td>" +
      usuario.id +
      "</td><td>" +
      usuario.nombre +
      " " +
      usuario.apellido +
      "</td><td>" +
      usuario.email +
      "</td><td>" +
      telefonoTexto +
      "</td><td>" +
      botonEliminar +
      "</td></tr>";

    listadoHTML += usuarioHTML;
  }

  //outerHTML ME PERMITE REEMPLAZAR L
  document.querySelector("#usuarios tbody").outerHTML = listadoHTML;
}

function getHeaders () {
  return {
      'Authorization': localStorage.token
    }
}

async function eliminarUsuario(id) {

  if(!confirm('¿Desea eliminar este usuario?')){
    return;  
  }

   const response = await fetch("api/usuarios/"+ id, {
    method: "DELETE",
    headers: getHeaders()
  });

  //carga la pagina como si fuese F5
  location.reload()

}
