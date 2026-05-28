package ejercicio3;

public class ValidadorUsuario {
    public boolean esCorreoValido(Usuario usuario) {
        return usuario.getCorreo() != null && usuario.getCorreo().contains("@");
    }

    public boolean esContrasenaSegura(Usuario usuario) {
        return usuario.getContrasena().length() >= 8;
    }
}