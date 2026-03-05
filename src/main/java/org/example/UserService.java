package org.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class UserService {
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/users";


// 1пункт
   public void createUser(User user) throws Exception{
       String body = "{"
               + "\"name\":\"" + user.getName() + "\","
               + "\"username\":\"" + user.getUsername() + "\","
               + "\"email\":\"" + user.getEmail() + "\""
               + "}";

       HttpClient client = HttpClient.newHttpClient();
       HttpRequest request = HttpRequest.newBuilder()
               .uri(URI.create(BASE_URL))
               .POST(HttpRequest.BodyPublishers.ofString(body))
               .header("Content-Type", "application/json")
               .build();

       HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
       System.out.println(response.body());
       System.out.println(response.statusCode());
   }
    //2 пункт
    public void updateUser(int id, User user) throws Exception{
        String body = "{"
                + "\"name\":\"" + user.getName() + "\","
                + "\"username\":\"" + user.getUsername() + "\","
                + "\"email\":\"" + user.getEmail() + "\""
                + "}";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(body))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        System.out.println(response.statusCode());

    }

   //3 пункт
   public void deleteUserById(int id) throws Exception{
       HttpClient client = HttpClient.newHttpClient();
       HttpRequest request = HttpRequest.newBuilder()
               .uri(URI.create(BASE_URL + "/" + id))
               .DELETE()
               .build();
       HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
       System.out.println(response.body());
       System.out.println(response.statusCode());
   }

    //4 пункт
    public void getAllUsers() throws Exception{
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        System.out.println(response.statusCode());

    }

    //5 пункт
    public void getUserById(int id) throws Exception{
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        System.out.println(response.statusCode());
    }

    public void getUserByUsername(String username) throws Exception{
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "?username=" + username))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        System.out.println(response.statusCode());
    }



}
