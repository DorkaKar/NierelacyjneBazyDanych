package org.example.zadanie1.redis;
import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class ClientJson {
    @JsonbProperty("id")
    private long id;
    @JsonbProperty("name")
    private String name;
    @JsonbProperty("surname")
    private String surname;

    @JsonbCreator
    public ClientJson(
            @JsonbProperty("id") long id,
            @JsonbProperty("name") String name,
            @JsonbProperty("surname") String surname) {
        this.id = id;
        this.name = name;
        this.surname = surname;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }


}
