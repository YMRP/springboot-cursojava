package com.cursojava.curso.dao;
import java.util.List;
import com.cursojava.curso.models.Usuario;

//esto puede asemejar a un type en typescript, ya que nos obliga a usar esta estructura a un objeto o variable

//Este código declara una interfaz llamada UsuarioDao que es parte del patrón DAO (Data Access Object).

public interface UsuarioDao {
    
    //“Debe existir un método llamado getUsuarios que retorne una lista de objetos Usuario.”
    List<Usuario> getUsuarios();

    public void eliminar(int id);

    public void registrar(Usuario usuario);

    Usuario verificarCredenciales(Usuario usuario);

}
