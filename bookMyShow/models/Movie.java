package lld.bookMyShow.models;

public class Movie {
    String id;
    String name;

    public Movie (String id, String name){
        this.id = id;
        this.name = name;
    }

    public String getId(){return this.id;}
    public String getName() {return this.name;}
}
