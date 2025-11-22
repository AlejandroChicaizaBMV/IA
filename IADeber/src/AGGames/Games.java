package AGGames;

import java.util.List;

public class Games {

    private String name;
    private List genre;
    private String rating;

    private double playStoreRating;
    private String year;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List getGenre() {
        return genre;
    }

    public void setGenre(List genre) {
        this.genre = genre;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public double getPlayStoreRating() {
        return playStoreRating;
    }

    public void setPlayStoreRating(double playStoreRating) {
        this.playStoreRating = playStoreRating;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    

    @Override
    public String toString() {
        return "Juego [Nombre=" + name + ", Genero=" + genre
                + ", Rating=" +  rating+ ", año de salida=" + year
                + "Rating de play store=" + playStoreRating+"]";
    }
}
