import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import io.github.cdimascio.dotenv.Dotenv;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gson gson = new Gson();
        Dotenv dotenv = Dotenv.load();

        HashMap mapaMonedas = new HashMap<>();
        mapaMonedas.put(1, "USD");
        mapaMonedas.put(2, "EUR");
        mapaMonedas.put(3, "MXN");
        mapaMonedas.put(4, "GBP");
        mapaMonedas.put(5, "JPY");
        mapaMonedas.put(6, "CAD");
        mapaMonedas.put(7, "CNY");
        mapaMonedas.put(8, "AUD");
        mapaMonedas.put(9, "CHF");
        mapaMonedas.put(10, "BRL");

        System.out.println("*** Conversor de Monedas ***");
        String menu = """
                [1] USD - Dólar Estadounidense
                [2] EUR - Euro
                [3] MXN - Peso Mexicano
                [4] GBP - Libra Esterlina
                [5] JPY - Yen Japonés
                [6] CAD - Dólar Canadiense
                [7] CNY - Yuan Chino
                [8] AUD - Dólar Australiano
                [9] CHF - Franco Suizo
                [10] BRL - Real Brasileño
                [0] SALIR DEL PROGRAMA""";

        while (true) {
            System.out.println("Seleccione la moneda de ORIGEN:");
            System.out.println(menu);
            System.out.println("¿Cuál es la moneda que quieres convertir?");
            int menuOrigen = scanner.nextInt();
            System.out.println("SEleccione la moneda de DESTINO:");
            System.out.println(menu);
            System.out.println("¿A qué tipo de moneda se va a convertir?");
            int menuDestino = scanner.nextInt();

            if (menuOrigen == 0 || menuDestino == 0) {
                System.out.println("Gracias por usar este programa ;)");
                break;
            }
            System.out.println("Ingresa la cantidad que deseas convertir:");
            double cantidad = scanner.nextDouble();
            String monedaOrigen = mapaMonedas.get(menuOrigen).toString();
            String monedaDestino = mapaMonedas.get(menuDestino).toString();

            String url = "https://v6.exchangerate-api.com/v6/" +
                    dotenv.get("APIKEY") + "/pair/" +
                    monedaOrigen + "/" +
                    monedaDestino;

            HttpClient cliente = HttpClient.newHttpClient();
            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            try {
                HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
                String json = respuesta.body();
                JSONExchange apiExchange = gson.fromJson(json, JSONExchange.class);
                double cambio = cantidad * apiExchange.conversion_rate();
                System.out.printf("El valor de $%.2f %s corresponde al valor final de $%.2f %s\n\n", cantidad, monedaOrigen, cambio, monedaDestino);
            } catch (Exception e) {
                System.out.println("Se recibio el siguiente error: " + e.getMessage());
            }
        }


    }
}