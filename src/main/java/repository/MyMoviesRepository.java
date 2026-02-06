package repository;

import infastructure.DbConfig;
import model.Movies;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MyMoviesRepository implements MoviesRepository {

    private final DbConfig db;

    public MyMoviesRepository(DbConfig db) {
        this.db = db;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM movies";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException("Kunne ikke tælle antal film", e);
        }
    }

    @Override
    public List<Movies> findAll() {
        String sql = "SELECT * FROM movies";

        List<Movies> result = new ArrayList<>();

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Movies movie = new Movies(
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getDouble("Score"),
                        rs.getString("release_date")
                );
                result.add(movie);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Kunne ikke tælle antal film", e);
        }
        return result;
    }

    @Override
    public List<Movies> searchByEmail(String email) {
        String sql = "SELECT *\n" +
                "FROM movies\n" +
                "JOIN favourites ON movies.id = favourites.movie_id\n" +
                "JOIN users ON users.id = favourites.user_id\n" +
                "WHERE email LIKE ?";

        List<Movies> result = new ArrayList<>();

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + email + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Movies movie = new Movies(
                            rs.getInt("Id"),
                            rs.getString("Name"),
                            rs.getDouble("Score"),
                            rs.getString("Release_date")
                    );
                    result.add(movie);
                }
            } catch (Exception e) {
                throw new DataAccessException("Fejl ved Email()", e);
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int findUserIdByEmail(String email) {
        String sql = "SELECT id FROM users WHERE email like ?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + email + "%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("ID");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Kunne ikke finde user id", e);
        }
        return -1;
    }

    @Override
    public int addFavourite(int userId, int movieId) {
        String sql = "INSERT INTO favourites (user_id, movie_id) VALUES (?, ?)";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, movieId);
            int rows = ps.executeUpdate();


            try {
                if (!con.getAutoCommit()) {
                    con.commit();
                }
            } catch (SQLException ignored) {
            }

            return rows;
        } catch (SQLException e) {
            throw new RuntimeException("Kunne ikke tilføje favorit", e);
        }
    }

    @Override
    public int removeFavourite(int userId, int movieId) {
        String sql = "DELETE FROM favourites WHERE user_id = ? AND movie_id = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, movieId);

            return ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Kunne ikke fjerne favorit");
        }
    }
}
