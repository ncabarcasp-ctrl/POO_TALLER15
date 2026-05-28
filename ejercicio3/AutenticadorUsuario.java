package ejercicio3;

public class AutenticadorUsuario {
    public boolean iniciarSesion(Usuario usuario, String correoIntento, String contrasenaIntento) {
        return usuario.getCorreo().equals(correoIntento) && usuario.getContrasena().equals(contrasenaIntento);
    }
}