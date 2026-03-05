package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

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


    //2 завдання
    public void writeLastPostComment(int userId) throws Exception{
       HttpClient client = HttpClient.newHttpClient();
       HttpRequest request = HttpRequest.newBuilder()
               .uri(URI.create(BASE_URL + "/" + userId + "/posts"))
               .GET()
               .build();
       HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
       String jsonPosts = response.body();
        ObjectMapper mapper = new ObjectMapper();
        List<Post> posts = mapper.readValue(
                jsonPosts,
                new TypeReference<List<Post>>() {}
        );
        Post lastpost = posts.stream()
                .max(Comparator.comparingInt(Post::getId))
                .orElse(null);

        int postId = lastpost.getId();

        HttpRequest commentRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/posts/" + postId + "/comments"))
                .GET()
                .build();
        HttpResponse<String> commentResponse =
                client.send(commentRequest, HttpResponse.BodyHandlers.ofString());

        String fileName = "user-" + userId + "-post-" + postId + "-comments.json";

        List<Comment> comments = mapper.readValue(
                commentResponse.body(),
                new TypeReference<List<Comment>>() {}
        );

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(new File(fileName), comments);

        System.out.println("Файл створено: " + fileName);

    }

    public void getOpenTodos(int userId) throws Exception{
       HttpClient client = HttpClient.newHttpClient();
       HttpRequest request = HttpRequest.newBuilder()
               .uri(URI.create(BASE_URL + "/" + userId + "/todos"))
               .GET()
               .build();
       HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
       String jsonTodos = response.body();
       ObjectMapper mapper = new ObjectMapper();
       List<Todo> todos = mapper.readValue(
               jsonTodos,
               new TypeReference<List<Todo>>() {
               }
               );
        todos.stream()
                .filter(todo -> todo.getCompleted() == false)
                .forEach(todo -> System.out.println(todo.toString()));



    }


}
