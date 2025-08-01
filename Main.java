import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Pokémon name or ID: ");
        String input = scanner.nextLine().toLowerCase();

        String url = "https://pokeapi.co/api/v2/pokemon/" + input;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String json = response.body();
                Gson gson = new Gson();
                Pokemon pokemon = gson.fromJson(json, Pokemon.class);

                System.out.println("\nPokémon Details:");
                System.out.println(pokemon);
            } else {
                System.out.println(" Pokémon not found! Please check the name or ID.");
            }
        } catch (Exception e) {
            System.out.println("Error fetching Pokémon data: " + e.getMessage());
        }
    }
}

