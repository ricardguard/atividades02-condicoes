public class Main {
    public static void main(String[] args) {
        String usuarioCorreto = "admin";
        String senhaCorreta = "12345";

        String usuarioDigitado = "admin";
        String senhaDigitada = "12345";

        if (usuarioDigitado.equals(usuarioCorreto) && senhaDigitada.equals(senhaCorreta)) {
            System.out.println("Login bem-sucedido!");
        } else {
            System.out.println("Usuário ou senha incorretos.");
        }
    }
}

