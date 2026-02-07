package com.ebac.modulo60;

import com.ebac.modulo60.dto.Telefono;
import com.ebac.modulo60.dto.Usuario;
import com.ebac.modulo60.model.TelefonoModel;
import com.ebac.modulo60.model.UsuarioModel;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Contexto {
    static EntityManagerFactory entityManagerFactory =
            Persistence.createEntityManagerFactory("connexionLocalMySQL");
    static EntityManager entityManager = entityManagerFactory.createEntityManager();

    public static void main(String[] args) {
        OperacionConUsuarios();
        OperacionConTelefonos();

        // Cerrar la conexion
        entityManager.close();
        entityManagerFactory.close();
    }

    private static void OperacionConUsuarios(){
        UsuarioModel usuarioModel = new UsuarioModel(entityManager);

        // Crear usuario
        /*Usuario usuarioCarmen = new Usuario();
        usuarioCarmen.setNombre("Carmen");
        usuarioCarmen.setEdad(380);
        usuarioModel.guardar(usuarioCarmen);

        // Obtener usuario
        Usuario usuario = usuarioModel.obtenerPorId(11);
        System.out.println("Usuario Carmen: " + usuario);*/

        /*Usuario usuario = usuarioModel.obtenerPorId(11);
        System.out.println("Usuario Carmen: " + usuario);

        // Actualizar usuario
        usuario.setEdad(28);
        usuarioModel.actualizar(usuario);

        Usuario usuarioCarmenActualizado = usuarioModel.obtenerPorId(11);
        System.out.println("Usuario Carmen actualizado: " + usuarioCarmenActualizado);*/

        /*Usuario usuario = usuarioModel.obtenerPorId(9);
        System.out.println("Usuario-3: " + usuario);

        usuarioModel.eliminar(usuario);
        usuario = usuarioModel.obtenerPorId(9);
        System.out.println("Usuario-3 eliminado: " + usuario);*/

        /*crearUsuarios(5, usuarioModel);

        usuarioModel.obtenerUsuarios()
                .forEach(System.out::println);*/
    }

    private static void OperacionConTelefonos() {
        TelefonoModel telefonoModel= new TelefonoModel(entityManager);

        // Crear Teléfono
        /*Telefono telefonoCarmen = new Telefono();
        telefonoCarmen.setIdUsuario(11);
        telefonoCarmen.setNumero("442-345-1765");
        telefonoCarmen.setTipo("Celular");
        telefonoModel.guardar(telefonoCarmen);*/

        // Obtener Teléfono
        /*Telefono telefono = telefonoModel.obtenerPorId(3);
        System.out.println("Datos del número de Carmen: " + telefono);

        // Actualizar Teléfono
        telefono.setNumero("446-193-1945");
        telefono.setTipo("Oficina");
        telefonoModel.actualizar(telefono);

        Telefono telefonoActualizado = telefonoModel.obtenerPorId(3);
        System.out.println("Datos telefónicos de Carmen actualizados: " + telefonoActualizado);*/

        /*Telefono telefono = telefonoModel.obtenerPorId(2);
        System.out.println("Datos telefónicos: " + telefono);

        //Eliminar Teléfono
        telefonoModel.eliminar(telefono);
        telefono = telefonoModel.obtenerPorId(2);
        System.out.println("Datos telefonos eliminado: " + telefono);*/

        Telefono telefono = telefonoModel.obtenerPorId(1);
        System.out.println("Datos del número telefónico: " + telefono);
        telefono.setNumero("55-2214-9628");
        telefonoModel.actualizar(telefono);
        telefonoModel.obtenerTelefonos()
                .forEach(System.out::println);
    }

    private static void crearUsuarios(int num, UsuarioModel usuarioModel) {
        Usuario usuario;
        for (int i = 0; i < num; i++) {
            usuario = new Usuario();
            usuario.setNombre("Usuario-"+i);
            usuario.setEdad(20+i);

            usuarioModel.guardar(usuario);
        }

    }
}
