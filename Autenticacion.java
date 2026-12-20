public class Autenticacion {
    public boolean validarCorreoInstitucional(String correo) {
        return correo != null && correo.endsWith("@ucacue.edu.ec");
    }
}
