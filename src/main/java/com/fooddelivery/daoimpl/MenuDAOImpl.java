package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.dao.MenuDAO;
import com.fooddelivery.model.Menu;
import com.fooddelivery.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {

	private static final String INSERT_QUERY =
			"INSERT INTO menu(restaurant_id,category_id,item_name,description,price,image_path,is_available) VALUES(?,?,?,?,?,?,?)";

	private static final String GET_BY_ID_QUERY =
			"SELECT * FROM menu WHERE menu_id=?";

	private static final String GET_BY_RESTAURANT_QUERY =
			"SELECT * FROM menu WHERE restaurant_id=?";

	private static final String GET_ALL_QUERY =
			"SELECT * FROM menu";

	private static final String UPDATE_QUERY =
			"UPDATE menu SET restaurant_id=?, category_id=?, item_name=?, description=?, price=?, image_path=?, is_available=? WHERE menu_id=?";

	private static final String DELETE_QUERY =
			"DELETE FROM menu WHERE menu_id=?";

	@Override
	public int addMenu(Menu menu) {

		int result = 0;

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY)) {

			pstmt.setInt(1, menu.getRestaurantId());
			pstmt.setInt(2, menu.getCategoryId());
			pstmt.setString(3, menu.getItemName());
			pstmt.setString(4, menu.getDescription());
			pstmt.setDouble(5, menu.getPrice());
			pstmt.setString(6, menu.getImagePath());
			pstmt.setBoolean(7, menu.isAvailable());

			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public Menu getMenuById(int menuId) {

		Menu menu = null;

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(GET_BY_ID_QUERY)) {

			pstmt.setInt(1, menuId);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {

				menu = extractMenu(rs);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return menu;
	}

	@Override
	public List<Menu> getMenuByRestaurantId(int restaurantId) {

		List<Menu> menus = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(GET_BY_RESTAURANT_QUERY)) {

			pstmt.setInt(1, restaurantId);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				menus.add(extractMenu(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return menus;
	}

	@Override
	public List<Menu> getAllMenus() {

		List<Menu> menus = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
			 Statement stmt = con.createStatement();
			 ResultSet rs = stmt.executeQuery(GET_ALL_QUERY)) {

			while (rs.next()) {

				menus.add(extractMenu(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return menus;
	}

	@Override
	public int updateMenu(Menu menu) {

		int result = 0;

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY)) {

			pstmt.setInt(1, menu.getRestaurantId());
			pstmt.setInt(2, menu.getCategoryId());
			pstmt.setString(3, menu.getItemName());
			pstmt.setString(4, menu.getDescription());
			pstmt.setDouble(5, menu.getPrice());
			pstmt.setString(6, menu.getImagePath());
			pstmt.setBoolean(7, menu.isAvailable());
			pstmt.setInt(8, menu.getMenuId());

			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public int deleteMenu(int menuId) {

		int result = 0;

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY)) {

			pstmt.setInt(1, menuId);

			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	private Menu extractMenu(ResultSet rs) throws Exception {

		Menu menu = new Menu();

		menu.setMenuId(rs.getInt("menu_id"));
		menu.setRestaurantId(rs.getInt("restaurant_id"));
		menu.setCategoryId(rs.getInt("category_id"));
		menu.setItemName(rs.getString("item_name"));
		menu.setDescription(rs.getString("description"));
		menu.setPrice(rs.getDouble("price"));
		menu.setImagePath(rs.getString("image_path"));
		menu.setAvailable(rs.getBoolean("is_available"));

		return menu;
	}
}
