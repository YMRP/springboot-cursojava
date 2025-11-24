package com.cursojava.curso.dao;

import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.cursojava.curso.models.Usuario;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/*
  @Repository — Marca la clase como un componente de acceso a datos (DAO)
  Estás diciendo a Spring:
   “Esta clase se encarga de acceder a la base de datos.”
 */
@Repository
@Transactional
public class UsarioDaoImp implements UsuarioDao {

    @PersistenceContext
    private EntityManager entityManager;

    /*
     * Es un administrador de entidades (objetos que representan tablas).
     * Es la interfaz principal que JPA usa para:
     * 
     * guardar (persist)
     * 
     * actualizar (merge)
     * 
     * eliminar (remove)
     * 
     * buscar (find)
     * 
     * crear consultas (query)
     */
    @SuppressWarnings("unchecked")
    @Override
    @Transactional
    public List<Usuario> getUsuarios() {

        // Usuario es el nombre de la clase, no de la tabla ni base de datos
        String query = "FROM Usuario";
        // List <Usuario> resultado = entityManager.createQuery(query).getResultList();
        return entityManager.createQuery(query).getResultList();

    }

    @Override
    public void eliminar(int id) {
        Usuario usuario = entityManager.find(Usuario.class, id);
        entityManager.remove(usuario);
    }

    @Override
    public void registrar(Usuario usuario) {
        entityManager.merge(usuario);
    }

    @Override
    public Usuario verificarCredenciales(Usuario usuario) {
        String query = "FROM Usuario WHERE email = :email";

        List<Usuario> lista = entityManager
                .createQuery(query, Usuario.class)
                .setParameter("email", usuario.getEmail())
                .getResultList();

        if (lista.isEmpty()) {
            return null;
        }
        // Se obtiene la contraseña de la lista del usuario
        String passwordHashed = lista.get(0).getPassword();
        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2i);
        // comparamos la contraseña que puso el usuario con la que obtenemos de la BD
        if (argon2.verify(passwordHashed, usuario.getPassword())){
            return lista.get((0));
        }

        return null;
        // devuelve true si la lista no esta vacia

    }

}
