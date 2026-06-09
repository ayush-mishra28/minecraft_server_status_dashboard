import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest;
import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;


public class Status {
    private String serverIP;
    private String endPoint;
    public void setJavaIP(String IP){
        serverIP = IP;
        endPoint = "https://api.mcsrvstat.us/3/" + serverIP;

    }
    public void setBedrockIP(String IP){
        serverIP = IP;
        endPoint = "https://api.mcsrvstat.us/bedrock/3/" + serverIP;
    }
    public String connectAPI(){
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endPoint)).GET().header("Accept", "application.json").build();

        try{
            HttpResponse<String>response = client.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper mapper = new ObjectMapper();

            JsonNode rootNode = mapper.readTree(response.body());

            String hostName = rootNode.get("hostname").asText();
            long onlinePlayers = rootNode.at("/players/online").asLong();
            long maxPlayers = rootNode.at("/players/max").asLong();
            String serverVersion = rootNode.path("version").asText();
            boolean isOnline = rootNode.get("online").asBoolean();
            int serverPort = rootNode.get("port").asInt();

            System.out.println("==========================================");
            System.out.println("           SERVER DETAILS FETCHED        ");
            System.out.println("==========================================");
            System.out.printf("Server Address: %s \n",hostName);
            System.out.printf("Server Port: %d \n",serverPort);
            if(isOnline == true) {
                System.out.println("Server Status: Online");
            } else if (isOnline == false) {
                System.out.println("Server Status: Offline");
            }
            System.out.println("Server Version: " + serverVersion);
            System.out.println("Players: " + onlinePlayers + "/" + maxPlayers);
            System.out.println("------------------------------------------");
            System.out.println("");
            System.out.println("==========================================");


        } catch (IOException | InterruptedException e){
            System.err.println("Request failed: " + e.getMessage());
            e.printStackTrace();
        }

        return serverIP;
    }

}
