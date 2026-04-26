package SportCenter_Registro;

public class Usuario {

    private final String user = "Basca";
    private final String psw = "12345";

    public boolean validar(String u, String p) {
        return user.equals(u) && psw.equals(p);
    }
}