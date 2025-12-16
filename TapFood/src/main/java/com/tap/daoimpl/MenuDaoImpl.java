package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDao;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDaoImpl implements MenuDao {

    // Add Menu
    @Override
    public void addMenu(Menu menu) {
        String query = "INSERT INTO menu (restaurant_id, item_name, description, price, ratings, is_available, image_path) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, menu.getRestaurantId());
            ps.setString(2, menu.getItemName());
            ps.setString(3, menu.getDescription());
            ps.setInt(4, menu.getPrice());
            ps.setDouble(5, menu.getRatings());
            ps.setBoolean(6, menu.isAvailable());
            ps.setString(7, menu.getImagePath());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get Menu by ID
    @Override
    public Menu getMenu(int menuId) {
        String query = "SELECT * FROM menu WHERE menu_id = ?";
        Menu menu = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, menuId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                menu = new Menu();
                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getInt("price"));
                menu.setRatings(rs.getDouble("ratings"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImagePath(rs.getString("image_path"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menu;
    }

    // Update Menu
    @Override
    public void updateMenu(Menu menu) {
        String query = "UPDATE menu SET restaurant_id = ?, item_name = ?, description = ?, price = ?, ratings = ?, is_available = ?, image_path = ? WHERE menu_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, menu.getRestaurantId());
            ps.setString(2, menu.getItemName());
            ps.setString(3, menu.getDescription());
            ps.setInt(4, menu.getPrice());
            ps.setDouble(5, menu.getRatings());
            ps.setBoolean(6, menu.isAvailable());
            ps.setString(7, menu.getImagePath());
            ps.setInt(8, menu.getMenuId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Menu
    @Override
    public void deleteMenu(int menuId) {
        String query = "DELETE FROM menu WHERE menu_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, menuId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get All Menus by Restaurant
    @Override
    public List<Menu> getAllMenusByRestaurant(int restaurantId) {
        String query = "SELECT * FROM menu WHERE restaurant_id = ?";
        List<Menu> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Menu menu = new Menu();
                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getInt("price"));
                menu.setRatings(rs.getDouble("ratings"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImagePath(rs.getString("image_path"));

                list.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}