package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDao;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class RestaurantDaoImpl implements RestaurantDao {

    @Override
    public void addRestaurant(Restaurant restaurant) {
        String sql = "INSERT INTO restaurant (restaurant_name, restaurant_address, restaurant_phone, rating, cusine_type, is_active, eta, admin_user_id, image_path) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, restaurant.getRestaurantName());
            ps.setString(2, restaurant.getRestaurantAddress());
            ps.setString(3, restaurant.getRestaurantPhone());
            ps.setDouble(4, restaurant.getRating());
            ps.setString(5, restaurant.getCusineType());
            ps.setBoolean(6, restaurant.isActive());
            ps.setString(7, restaurant.getEta());
            ps.setInt(8, restaurant.getAdminUserId());
            ps.setString(9, restaurant.getImagePath());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                restaurant.setRestaurantId(rs.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {
        String sql = "SELECT * FROM restaurant WHERE restaurant_id = ?";
        Restaurant restaurant = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                restaurant = mapRestaurant(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurant;
    }

    @Override
    public void updateRestaurant(Restaurant restaurant) {
        String sql = "UPDATE restaurant SET restaurant_name=?, restaurant_address=?, restaurant_phone=?, rating=?, cusine_type=?, is_active=?, eta=?, admin_user_id=?, image_path=? WHERE restaurant_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, restaurant.getRestaurantName());
            ps.setString(2, restaurant.getRestaurantAddress());
            ps.setString(3, restaurant.getRestaurantPhone());
            ps.setDouble(4, restaurant.getRating());
            ps.setString(5, restaurant.getCusineType());
            ps.setBoolean(6, restaurant.isActive());
            ps.setString(7, restaurant.getEta());
            ps.setInt(8, restaurant.getAdminUserId());
            ps.setString(9, restaurant.getImagePath());
            ps.setInt(10, restaurant.getRestaurantId());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int restaurantId) {
        String sql = "DELETE FROM restaurant WHERE restaurant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        String sql = "SELECT * FROM restaurant";
        List<Restaurant> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRestaurant(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Restaurant mapRestaurant(ResultSet rs) throws SQLException {
        Restaurant r = new Restaurant();
        r.setRestaurantId(rs.getInt("restaurant_id"));
        r.setRestaurantName(rs.getString("restaurant_name"));
        r.setRestaurantAddress(rs.getString("restaurant_address"));
        r.setRestaurantPhone(rs.getString("restaurant_phone"));
        r.setRating(rs.getDouble("rating"));
        r.setCusineType(rs.getString("cusine_type"));
        r.setActive(rs.getBoolean("is_active"));
        r.setEta(rs.getString("eta"));
        r.setAdminUserId(rs.getInt("admin_user_id"));
        r.setImagePath(rs.getString("image_path"));
        return r;
    }
} 
