// Call the dataTables jQuery plugin

//esta funcion se carga cuando se incialzia la pagina
$(document).ready(function () {
  //ON READY
});

async function registrarUsuarios() {
  //este url de fetch viene de mi controlador de usuarios, para traer la lista de usuarios (ArrayList<>() de java)

  let datos = {};

  datos.nombre = document.getElementById("txtNombre").value;
  datos.apellido = document.getElementById("txtApellido").value;

  datos.email = document.getElementById("txtEmail").value;

  datos.password = document.getElementById("txtPassword").value;
  let repetirPassword = document.getElementById("txtRepetirPassword").value;

  if (repetirPassword != datos.password) {
    alert("La contraseña es diferente");
    return;
  }

  const response = await fetch("api/usuarios", {
    method: "POST",
    body: JSON.stringify(datos),
    headers: {
      "Content-Type": "application/json",
    },
  });

  alert("La cuenta fue creada con exito")
  window.location.href = 'login.html'

}
