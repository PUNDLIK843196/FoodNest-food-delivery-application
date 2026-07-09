package com.fooddelivery.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.dao.AddressDAO;
import com.fooddelivery.model.Address;
import com.fooddelivery.util.DBConnection;

public class AddressDAOImpl implements AddressDAO {

@Override
public boolean addAddress(Address address) {

    String sql = "INSERT INTO addresses(user_id,address_line,city,state,pincode,is_default) VALUES(?,?,?,?,?,?)";

    try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, address.getUserId());
        ps.setString(2, address.getAddressLine());
        ps.setString(3, address.getCity());
        ps.setString(4, address.getState());
        ps.setString(5, address.getPincode());
        ps.setBoolean(6, address.isDefault());

        return ps.executeUpdate() > 0;

    } catch(Exception e) {
        e.printStackTrace();
    }

    return false;
}

@Override
public Address getAddressById(int addressId) {

    Address address = null;

    String sql = "SELECT * FROM addresses WHERE address_id=?";

    try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, addressId);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            address = new Address();

            address.setAddressId(rs.getInt("address_id"));
            address.setUserId(rs.getInt("user_id"));
            address.setAddressLine(rs.getString("address_line"));
            address.setCity(rs.getString("city"));
            address.setState(rs.getString("state"));
            address.setPincode(rs.getString("pincode"));
            address.setDefault(rs.getBoolean("is_default"));
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return address;
}

@Override
public List<Address> getAddressesByUserId(int userId) {

    List<Address> list = new ArrayList<>();

    String sql = "SELECT * FROM addresses WHERE user_id=?";

    try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            Address address = new Address();

            address.setAddressId(rs.getInt("address_id"));
            address.setUserId(rs.getInt("user_id"));
            address.setAddressLine(rs.getString("address_line"));
            address.setCity(rs.getString("city"));
            address.setState(rs.getString("state"));
            address.setPincode(rs.getString("pincode"));
            address.setDefault(rs.getBoolean("is_default"));

            list.add(address);
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return list;
}

@Override
public boolean updateAddress(Address address) {

    String sql = "UPDATE addresses SET address_line=?,city=?,state=?,pincode=? WHERE address_id=?";

    try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, address.getAddressLine());
        ps.setString(2, address.getCity());
        ps.setString(3, address.getState());
        ps.setString(4, address.getPincode());
        ps.setInt(5, address.getAddressId());

        return ps.executeUpdate() > 0;

    } catch(Exception e) {
        e.printStackTrace();
    }

    return false;
}

@Override
public boolean deleteAddress(int addressId) {

    String sql = "DELETE FROM addresses WHERE address_id=?";

    try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, addressId);

        return ps.executeUpdate() > 0;

    } catch(Exception e) {
        e.printStackTrace();
    }

    return false;
}

@Override
public boolean setDefaultAddress(int userId, int addressId) {

    try(Connection con = DBConnection.getConnection()) {

        String resetSql =
                "UPDATE addresses SET is_default=false WHERE user_id=?";

        PreparedStatement ps1 =
                con.prepareStatement(resetSql);

        ps1.setInt(1, userId);
        ps1.executeUpdate();

        String updateSql =
                "UPDATE addresses SET is_default=true WHERE address_id=?";

        PreparedStatement ps2 =
                con.prepareStatement(updateSql);

        ps2.setInt(1, addressId);

        return ps2.executeUpdate() > 0;

    } catch(Exception e) {
        e.printStackTrace();
    }

    return false;
}

@Override
public Address getDefaultAddress(int userId) {

    Address address = null;

    String sql =
            "SELECT * FROM addresses WHERE user_id=? AND is_default=true";

    try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            address = new Address();

            address.setAddressId(rs.getInt("address_id"));
            address.setUserId(rs.getInt("user_id"));
            address.setAddressLine(rs.getString("address_line"));
            address.setCity(rs.getString("city"));
            address.setState(rs.getString("state"));
            address.setPincode(rs.getString("pincode"));
            address.setDefault(rs.getBoolean("is_default"));
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return address;
}
}
