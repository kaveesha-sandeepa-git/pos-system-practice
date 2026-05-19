package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.models.Customer;
import com.kaveesha.pos.system.payload.Response.ApiResponse;
import com.kaveesha.pos.system.repository.CustomerRepository;
import com.kaveesha.pos.system.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;


    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) throws Exception {
        Customer existingCustomer = customerRepository.findById(id).orElseThrow(() -> new Exception("Customer not found"));

        existingCustomer.setFullName(customer.getFullName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhone(customer.getPhone());


        return customerRepository.save(existingCustomer);
    }

    @Override
    public void deleteCustomer(Long id) throws Exception {

        Customer existingCustomer = customerRepository.findById(id).orElseThrow(() -> new Exception("Customer not found"));

        customerRepository.delete(existingCustomer);


    }

    @Override
    public Customer getCustomerById(Long id) throws Exception {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new Exception("Customer not found"));

        return customer;
    }

    @Override
    public List<Customer> getAllCustomers() throws Exception {

        return customerRepository.findAll();

    }

    @Override
    public List<Customer> searchCustomer(String keyword) throws Exception {
        return customerRepository.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword,keyword);
    }
}
