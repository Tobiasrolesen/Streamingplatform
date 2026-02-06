package service;

import model.Movies;
import repository.MyMoviesRepository;

import java.util.List;

public class MovieService {
    private final MyMoviesRepository repo;

    public MovieService(MyMoviesRepository repo) {
        this.repo = repo;
    }

    public List<Movies> findAll() {
        return repo.findAll();
    }

    public List<Movies> searchByEmail(String text) {
        return repo.searchByEmail(text);
    }

    public int findUserIdByEmail(String email) {
        return repo.findUserIdByEmail(email);
    }

    public void addFavourites(int userId, Movies movie) {
        int rows = repo.addFavourite(userId, movie.getId());
    }

    public boolean removeFavourites(int userId, Movies movie) {
        return repo.removeFavourite(userId, movie.getId()) > 0;
    }
}
