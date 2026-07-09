package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.Menu;

public interface MenuDAO {

	int addMenu(Menu menu);

	Menu getMenuById(int menuId);

	List<Menu> getMenuByRestaurantId(int restaurantId);

	List<Menu> getAllMenus();

	int updateMenu(Menu menu);

	int deleteMenu(int menuId);
}
