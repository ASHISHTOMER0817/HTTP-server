import java.net.http.HttpRequest;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
// import 


public class Sender{

      public static void main(String[] args){
            HttpRequest request = HttpRequest.newBuilder("www.google.com").method("GET").headers("name:", "malika arjun kadge").build();
            HttpClient.builder build = HttpClient.newBuilder()
            HttpClient client = build.build();
            //  Body handlers has to be sent with each request as they are responsible for handling the response.
            HttpResponse<String> response = client.send(request, BodyHandlers.toString());
      }
}