package dev.parvati.uniqueblogs.service;

import dev.parvati.uniqueblogs.model.Blog;
import dev.parvati.uniqueblogs.model.User;
import dev.parvati.uniqueblogs.model.Comment;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ApiClientService {

    private final RestTemplate rest = new RestTemplate();
    private final String BASE = "https://jsonplaceholder.typicode.com";

    public List<Blog> fetchAllBlogs(){
        ResponseEntity<List<Blog>> resp = rest.exchange(
                BASE + "/posts",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Blog>>() {});
        return resp.getBody();
    }

    public List<User> fetchAllUsers(){
        ResponseEntity<List<User>> resp = rest.exchange(
                BASE + "/users",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<User>>() {});
        return resp.getBody();
    }

    public Optional<User> fetchUser(Integer id){
        try {
            User u = rest.getForObject(BASE + "/users/{id}", User.class, id);
            return Optional.ofNullable(u);
        } catch (Exception ex){
            return Optional.empty();
        }
    }

    public List<Comment> fetchCommentsForPost(Integer postId){
        ResponseEntity<List<Comment>> resp = rest.exchange(
                BASE + "/posts/" + postId + "/comments",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Comment>>() {});
        return resp.getBody();
    }

    public List<Comment> fetchCommentsByUser(Integer userId){
        ResponseEntity<List<Comment>> resp = rest.exchange(
                BASE + "/users/" + userId + "/comments",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Comment>>() {});
        return resp.getBody();
    }

    public List<Blog> fetchPostsByUser(Integer userId){
        ResponseEntity<List<Blog>> resp = rest.exchange(
                BASE + "/users/" + userId + "/posts",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Blog>>() {});
        return resp.getBody();
    }

    // simple search on title/body
    public List<Blog> searchBlogs(String q){
        if(q==null || q.isBlank()) return fetchAllBlogs();
        String lower=q.toLowerCase();
        return fetchAllBlogs().stream()
                .filter(b -> (b.getTitle()!=null && b.getTitle().toLowerCase().contains(lower)) ||
                             (b.getBody()!=null && b.getBody().toLowerCase().contains(lower)))
                .collect(Collectors.toList());
    }

    public List<User> searchUsers(String q){
        if(q==null || q.isBlank()) return fetchAllUsers();
        String lower=q.toLowerCase();
        return fetchAllUsers().stream()
                .filter(u -> (u.getName()!=null && u.getName().toLowerCase().contains(lower)) ||
                             (u.getUsername()!=null && u.getUsername().toLowerCase().contains(lower)) ||
                             (u.getEmail()!=null && u.getEmail().toLowerCase().contains(lower)))
                .collect(Collectors.toList());
    }

    public List<Blog> sortBlogs(List<Blog> list, String by){
        if(by==null) return list;
        return list.stream().sorted(Comparator.comparing(b -> {
            if("title".equals(by)) return b.getTitle()==null? "": b.getTitle();
            if("id".equals(by)) return b.getId()==null? Integer.valueOf(0): b.getId();
            return b.getId();
        }, Comparator.nullsLast(Comparator.naturalOrder()))).collect(Collectors.toList());
    }

    public List<User> sortUsers(List<User> list, String by){
        if(by==null) return list;
        return list.stream().sorted(Comparator.comparing(u -> {
            if("name".equals(by)) return u.getName()==null? "": u.getName();
            if("id".equals(by)) return u.getId()==null? Integer.valueOf(0): u.getId();
            return u.getId();
        }, Comparator.nullsLast(Comparator.naturalOrder()))).collect(Collectors.toList());
    }
}
