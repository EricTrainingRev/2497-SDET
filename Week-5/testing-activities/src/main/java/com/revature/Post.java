package com.revature;

/**
 * A Java Bean representing a JSONPlaceholder post.
 *
 * This is the test object for the serialization level: REST Assured
 * serializes it into JSON for request bodies, and deserializes JSON
 * responses back into it (study guide section 4.4). Because it is a
 * properly shaped bean (no-args constructor, getters and setters), Jackson
 * needs no extra configuration.
 */
public class Post {

    private int userId;
    private int id;
    private String title;
    private String body;

    public Post() {
    }

    public Post(int userId, int id, String title, String body) {
        this.userId = userId;
        this.id = id;
        this.title = title;
        this.body = body;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
