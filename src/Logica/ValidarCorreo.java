
package Logica;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidarCorreo {
    private static final String patronEmail= "^[_A-Za-z0-9\\+]+(\\.[_A-Za-z0-9-]+)*@"+"[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

    public static boolean validarCorreo (String correo){
        Pattern patron= Pattern.compile(patronEmail);
        Matcher matcher= patron.matcher(correo);
        return matcher.matches();
    }
}
