package br.com.ripplo.modules.email.utils;

public class ConstantesEmail {

    ConstantesEmail() {
    }

    public static final String UTF_8 = "UTF-8";
    public static final String ABERTURA_CONTEUDO = "<body> <div class=\"container\">";
    public static final String FECHAMENTO_CONTEUDO = "</div> </body> </html>";

    public static String geraHeadHtmEmail(String tituloHead) {
        return "<!DOCTYPE html>" +
                "<html lang=\"en\">" +
                "<head>" +
                "<meta charset=\"UTF-8\"> " +
                "<meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\"> " +
                "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
                "<style>" +
                "body {" +
                "font-family: Arial, sans-serif;" +
                "background-color: #f4f4f4;" +
                "padding: 20px;" +
                "}" +
                ".container {" +
                "max-width: 600px;" +
                "margin: 0 auto;" +
                "background-color: #fff;" +
                "padding: 20px;" +
                "border-radius: 5px;" +
                "box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);" +
                "}" +
                "h1 {" +
                "color: #333;" +
                "}" +
                "p {" +
                "color: #666;" +
                "margin-bottom: 10px;" +
                "}" +
                ".ii a[href] {" +
                "color: #FFF;" +
                "}" +
                ".button {" +
                "display: inline-block;" +
                "padding: 10px 20px;" +
                "background-color: #007bff;" +
                "color: #fff;" +
                "text-decoration: none;" +
                "border-radius: 3px;" +
                "}" +
                ".button:hover {" +
                "background-color: #0056b3;" +
                "}" +
                ".footer { font-size: 0.5rem; } " +
                "</style>" +
                "<title>" + tituloHead + "</title>" +
                "</head>";
    }

    public static String geraTituloEmail(String tituloEmail) {
        return "<h1>" + tituloEmail + "</h1>";
    }

    public static String geraSaudacoesEmailComNomeDoCliente(String nomeDoCliente) {
        return "<p>Olá, <strong>" + nomeDoCliente + "</strong> !</p>";
    }
}
