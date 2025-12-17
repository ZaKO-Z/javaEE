package com.example.miaosha.service;

import com.example.miaosha.model.Address;
import com.example.miaosha.model.User;
import com.example.miaosha.repository.AddressRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public List<Address> listByUser(User user) {
        return addressRepository.findByUser(user);
    }

    public Address create(User user, Address address) {
        address.setUser(user);
        return addressRepository.save(address);
    }

    public Address update(Address updated) {
        Address existing = addressRepository.findById(updated.getId()).orElseThrow();
        existing.setReceiverName(updated.getReceiverName());
        existing.setReceiverPhone(updated.getReceiverPhone());
        existing.setFullAddress(updated.getFullAddress());
        existing.setDefaultAddress(updated.getDefaultAddress());
        return addressRepository.save(existing);
    }

    public void delete(Long id) {
        addressRepository.deleteById(id);
    }

    public Address findById(Long id) {
        return addressRepository.findById(id).orElseThrow();
    }
}


