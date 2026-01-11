import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;

public class Main implements HttpHandler, AutoCloseable, Request extends HttpExchange{

            // when we create a server(essetially we are just creating a service inside a machine that should have a port to talk to the other machines),
            // then we introduce backlog after which we stops storing the requests in buffer.
            // HttpHandler
            // {
                  // this handles the requests and response.
                  // we override a handle method of HttpExchange,
                  // this HttpExchange has many methods inside it that are responsible for connection. 
                  // it is a life-cycle of HttpExchange -
                  //  1. getRequestMethod() 
                  // 2. getRequestHeaders()
                  // 3. getRequestBody()
                  // 4. getResponseHeaders()
                  // 5. sendResponseHeaders(int,long)
                  // 6. getResponseBody()
                  // Each method of HttpExchange has many methods inside them to get different things.
            // }

            @Override
            public void handle(HttpExchange exchange){
                 int[] buffer = exchange.getRequestBody().readAllBytes();
                 
            }

      public static void main(String[] args){
            HttpServer.create(InetSocketAddress(8080), 4, "/", handle(exchange()))
      }

      
}