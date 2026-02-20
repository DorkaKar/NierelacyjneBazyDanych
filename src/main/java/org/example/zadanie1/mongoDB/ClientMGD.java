package org.example.zadanie1.mongoDB;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class ClientMGD {
    @BsonProperty("id")
    private long id;
    @BsonProperty("name")
    private String name;
    @BsonProperty("surname")
    private String surname;


        @BsonCreator
    public ClientMGD(
                  @BsonProperty("id") long id,
                  @BsonProperty("name") String name,
                  @BsonProperty("surname") String surname) {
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
