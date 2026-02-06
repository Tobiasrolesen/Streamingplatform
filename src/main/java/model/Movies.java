package model;

public class Movies {
    int id;
    String name;
    Double score;
    String release_date;

    public Movies(int id, String name, Double score, String release_date) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.release_date = release_date;
    }

    public int getId(){
        return id;
    }
    public void setId(){
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public void setName(){
        this.name = name;
    }

    public Double getScore(){
        return score;
    }
    public void setScore(){
        this.score = score;
    }

    public String getRelease_date(){
        return release_date;
    }
    public String releaseDate(){
        return release_date;
    }
    public void setReleaseDate(){
        this.release_date = release_date;
    }

    @Override
    public String toString() {
        return "Movies:" + id + ", name:" + name + ", score:" + score + ", release_date:" + release_date;
    }
}
