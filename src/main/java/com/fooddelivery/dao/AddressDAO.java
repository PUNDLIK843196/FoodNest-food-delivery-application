package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.Address;

public interface AddressDAO {

    boolean addAddress(Address address);

    Address getAddressById(int addressId);

    List<Address> getAddressesByUserId(int userId);

    boolean updateAddress(Address address);

    boolean deleteAddress(int addressId);

    boolean setDefaultAddress(int userId, int addressId);

    Address getDefaultAddress(int userId);
}
