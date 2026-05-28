package ejercicio3;

public class PruebaUsuario {

    public static void main(String[] args) {

        Usuario usuario = new Usuario(
                "Natalia",
                "natalia@gmail.com",
                "12345678"
        );

        ValidadorUsuario validador =
                new ValidadorUsuario();

        AutenticadorUsuario autenticador =
                new AutenticadorUsuario();

        System.out.println("--- Sistema de Usuarios ---");

        System.out.println(
            "Correo válido: "
            + validador.esCorreoValido(usuario)
        );

        System.out.println(
            "Contraseña segura: "
            + validador.esContrasenaSegura(usuario)
        );

        boolean acceso =
                autenticador.iniciarSesion(
                        usuario,
                        "natalia@gmail.com",
                        "12345678"
                );

        System.out.println(
            "Inicio de sesión exitoso: "
            + acceso
        );
    }
}