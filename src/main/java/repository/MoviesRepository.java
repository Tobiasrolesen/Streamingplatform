package repository;

import model.Movies;

import java.util.List;

public interface MoviesRepository {
    int count();
    List<Movies> findAll();
    List<Movies> searchByEmail(String text);
    int removeFavourite(int userId, int movieId);
    int addFavourite(int userId, int movieId);
    int findUserIdByEmail(String email);
}
